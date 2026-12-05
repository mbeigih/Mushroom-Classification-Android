B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.3
@EndOfDesignText@

'========================================================
' SVMModel.bas
' Offline SVM Classification
' UCI Mushroom Dataset
'========================================================

Sub Process_Globals

	Private SVMData As Map

	Private SVMFeatures As List
	Private SupportVectors As List
	Private DualCoefficients As List

	Private NumClasses As Int
	Private NumEncodedFeatures As Int
	Private IsLoaded As Boolean = False

	Private KernelType As String
	Private Gamma As Double
	Private Degree As Int
	Private Coef0 As Double
	Private Intercept As Double

End Sub


'========================================================
' 1. Load SVM JSON Model
'========================================================

Public Sub LoadModel(FileDir As String, FileName As String)

	IsLoaded = False

	Dim Parser As JSONParser

	Parser.Initialize(File.ReadString(FileDir, FileName))

	SVMData = Parser.NextObject

	SVMFeatures = SVMData.Get("features")

	SupportVectors = SVMData.Get("support_vectors")

	DualCoefficients = SVMData.Get("dual_coef")

	KernelType = SVMData.Get("kernel")

	Gamma = SVMData.Get("gamma")

	Degree = SVMData.Get("degree")

	Coef0 = SVMData.Get("coef0")

	Intercept = SVMData.Get("intercept")

	NumEncodedFeatures = SVMData.Get("n_encoded_features")

	Dim Classes As List = SVMData.Get("classes")

	NumClasses = Classes.Size

	IsLoaded = True

	Log("SVM model loaded successfully.")
	Log("Kernel: " & KernelType)
	Log("Support vectors: " & SupportVectors.Size)

End Sub


'========================================================
' 2. One-Hot Encoding
'========================================================

Private Sub EncodeInput(InputValues As List) As Double()

	Dim X(NumEncodedFeatures) As Double

	For i = 0 To SVMFeatures.Size - 1

		Dim Info As Map = SVMFeatures.Get(i)

		Dim Categories As List = Info.Get("categories")

		Dim Offset As Int = Info.Get("offset")

		Dim InputValue As String = InputValues.Get(i)

		' Handle missing values
		If InputValue = "" Or InputValue = "?" Then

			InputValue = Info.Get("fill_value")

		End If

		Dim CategoryIndex As Int = Categories.IndexOf(InputValue)

		' Unknown category: all corresponding values remain zero
		If CategoryIndex >= 0 Then

			X(Offset + CategoryIndex) = 1

		End If

	Next

	Return X

End Sub


'========================================================
' 3. Dot Product
'========================================================

Private Sub DotProduct(X() As Double, SV As List) As Double

	Dim Result As Double = 0

	For i = 0 To NumEncodedFeatures - 1

		Result = Result + X(i) * SV.Get(i)

	Next

	Return Result

End Sub


'========================================================
' 4. Calculate Kernel
'========================================================

Private Sub CalculateKernel(X() As Double, SV As List) As Double

	Dim Dot As Double = DotProduct(X, SV)

	Select KernelType

		Case "linear"

			Return Dot

		Case "rbf"

			Dim Distance As Double = 0

			For i = 0 To NumEncodedFeatures - 1

				Dim Difference As Double = _
                    X(i) - SV.Get(i)

				Distance = Distance + _
                    Difference * Difference

			Next

			Return Power(cE, -Gamma * Distance)'Exp(-Gamma * Distance)

		Case "poly"

			Dim Base As Double = Gamma * Dot + Coef0

			Dim Result As Double = 1

			For i = 1 To Degree

				Result = Result * Base

			Next

			Return Result

		Case "sigmoid"

			Dim Z As Double = Gamma * Dot + Coef0

			If Z > 20 Then Return 1

			If Z < -20 Then Return -1

			Dim E As Double = Power(cE, 2*z)'Exp(2 * Z)

			Return (E - 1) / (E + 1)

		Case Else

			Return 0

	End Select

End Sub


'========================================================
' 5. SVM Decision Function
'========================================================

Private Sub DecisionFunction(X() As Double) As Double

	Dim Decision As Double = Intercept

	For i = 0 To SupportVectors.Size - 1

		Dim SV As List = SupportVectors.Get(i)

		Dim KernelValue As Double = CalculateKernel(X, SV)

		Decision = Decision + _
            DualCoefficients.Get(i) * KernelValue

	Next

	Return Decision

End Sub


'========================================================
' 6. Predict Mushroom Class
'========================================================

Public Sub Predict(InputValues As List) As String

	If IsLoaded = False Then

		Return "ERROR: SVM model not loaded"

	End If

	If InputValues.Size <> SVMFeatures.Size Then

		Return "ERROR: Expected " & SVMFeatures.Size & " features"

	End If

	' Encode input
	Dim X() As Double = EncodeInput(InputValues)

	' Calculate SVM decision function
	Dim Decision As Double = DecisionFunction(X)

	Dim Classes As List = SVMData.Get("classes")

	Dim PredictedClass As Int

	' Binary SVC decision convention:
	' Positive decision -> classes[1]
	' Zero or negative -> classes[0]

	If Decision > 0 Then

		PredictedClass = Classes.Get(1)

	Else

		PredictedClass = Classes.Get(0)

	End If

	Dim ClassName As String

	If PredictedClass = 0 Then

		ClassName = "Edible"

	Else

		ClassName = "Poisonous"

	End If

	Dim Result As String

	Result = "Predicted class: " & ClassName & CRLF

	Result = Result & "Class code: " & PredictedClass & CRLF

	Result = Result & "Decision function: " & _
        NumberFormat(Decision, 1, 8)

	Log(Result)

	Return Result

End Sub
