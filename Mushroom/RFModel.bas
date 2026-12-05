B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.3
@EndOfDesignText@

'========================================================
' RFModel.bas
' Random Forest Prediction for UCI Mushroom Dataset
'========================================================

Sub Process_Globals

	Private RFModel As Map
	Private RFFeatures As List
	Private RFTrees As List

	Private NumClasses As Int
	Private NumEncodedFeatures As Int

	Private IsLoaded As Boolean = False

End Sub

'========================================================
' 1. Load JSON Model
'========================================================

Public Sub LoadModel(FileDir As String, FileName As String)

	IsLoaded = False

	Dim Parser As JSONParser

	Parser.Initialize(File.ReadString(FileDir, FileName))

	RFModel = Parser.NextObject

	RFFeatures = RFModel.Get("features")
	RFTrees = RFModel.Get("trees")

	Dim Classes As List = RFModel.Get("classes")

	NumClasses = Classes.Size

	NumEncodedFeatures = RFModel.Get("n_encoded_features")

	IsLoaded = True

	Log("Random Forest model loaded.")
	Log("Number of trees: " & RFTrees.Size)
	Log("Encoded features: " & NumEncodedFeatures)

End Sub

'========================================================
' 2. Convert 22 Raw Categorical Inputs to One-Hot Vector
'
' InputValues:
' List containing the 22 original mushroom attributes
'========================================================

Private Sub EncodeInput(InputValues As List) As Double()

	Dim X(NumEncodedFeatures) As Double

	For i = 0 To RFFeatures.Size - 1

		Dim Info As Map = RFFeatures.Get(i)

		Dim Categories As List = Info.Get("categories")

		Dim Offset As Int = Info.Get("offset")

		Dim InputValue As String = InputValues.Get(i)

		' Handle missing values exactly as in Python
		If InputValue = "" Or InputValue = "?" Then
			InputValue = Info.Get("fill_value")
		End If

		' Find category index
		Dim CategoryIndex As Int = Categories.IndexOf(InputValue)

		' Unknown categories are ignored
		If CategoryIndex >= 0 Then

			X(Offset + CategoryIndex) = 1

		End If

	Next

	Return X

End Sub

'========================================================
' 3. Predict One Tree
'========================================================

Private Sub PredictTree(Tree As Map, X() As Double) As Double()

	Dim LeftNodes As List = Tree.Get("left")
	Dim RightNodes As List = Tree.Get("right")
	Dim Features As List = Tree.Get("feature")
	Dim Thresholds As List = Tree.Get("threshold")
	Dim Probabilities As List = Tree.Get("probabilities")

	Dim Node As Int = 0

	' Traverse until a leaf node is reached
	Do While True

		Dim FeatureIndex As Int = Features.Get(Node)

		' Feature = -2 means leaf node
		If FeatureIndex < 0 Then Exit

		Dim Threshold As Double = Thresholds.Get(Node)

		If X(FeatureIndex) <= Threshold Then

			Node = LeftNodes.Get(Node)

		Else

			Node = RightNodes.Get(Node)

		End If

	Loop

	' Get class probabilities at the leaf
	Dim LeafProbabilities As List = Probabilities.Get(Node)

	Dim Result(NumClasses) As Double

	For i = 0 To NumClasses - 1

		Result(i) = LeafProbabilities.Get(i)

	Next

	Return Result

End Sub

'========================================================
' 4. Random Forest Prediction
'========================================================

Public Sub Predict(InputValues As List) As String

	If IsLoaded = False Then

		Return "ERROR: Model not loaded"

	End If

	If InputValues.Size <> RFFeatures.Size Then

		Return "ERROR: Expected " & RFFeatures.Size & " features"

	End If

	' One-Hot encoding
	Dim X() As Double = EncodeInput(InputValues)

	' Accumulate probabilities
	Dim TotalProbabilities(NumClasses) As Double

	For t = 0 To RFTrees.Size - 1

		Dim Tree As Map = RFTrees.Get(t)

		Dim TreeProbabilities() As Double = PredictTree(Tree, X)

		For c = 0 To NumClasses - 1

			TotalProbabilities(c) = _
                TotalProbabilities(c) + TreeProbabilities(c)

		Next

	Next

	' Average probabilities
	For c = 0 To NumClasses - 1

		TotalProbabilities(c) = _
            TotalProbabilities(c) / RFTrees.Size

	Next

	' Find predicted class
	Dim BestClass As Int = 0

	For c = 1 To NumClasses - 1

		If TotalProbabilities(c) > TotalProbabilities(BestClass) Then

			BestClass = c

		End If

	Next

	Dim Classes As List = RFModel.Get("classes")

	Dim PredictedClass As Int = Classes.Get(BestClass)

	Dim ClassName As String

	If PredictedClass = 0 Then

		ClassName = "Edible"

	Else

		ClassName = "Poisonous"

	End If

	Dim Result As String

	Result = "Predicted class: " & ClassName & CRLF

	Result = Result & "Class code: " & PredictedClass & CRLF

	Result = Result & "P(Edible): " & _
        NumberFormat(TotalProbabilities(0), 1, 6) & CRLF

	Result = Result & "P(Poisonous): " & _
        NumberFormat(TotalProbabilities(1), 1, 6)

	Log(Result)

	Return Result

End Sub