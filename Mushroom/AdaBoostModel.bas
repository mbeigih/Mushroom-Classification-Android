B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.3
@EndOfDesignText@

'========================================================
' AdaBoostModel.bas
'
' Offline AdaBoost SAMME Classification
' Mushroom Edible / Poisonous Prediction
'
' B4A Version: 13.30
'
' Input:
'   22 categorical mushroom attributes
'
' Output:
'   Class 0 = Edible
'   Class 1 = Poisonous
'
' Probability:
'   Compatible with sklearn SAMME binary predict_proba
'
'========================================================

Sub Process_Globals

	Private Model As Map

	Private FeaturesInfo As List
	Private Trees As List
	Private Classes As List
	Private EstimatorWeights As List

	Private NumOriginalFeatures As Int
	Private NumEncodedFeatures As Int
	Private NumEstimators As Int

	Private IsLoaded As Boolean = False

	Private LastPrediction As Int = -1

	Private LastProbabilityEdible As Double
	Private LastProbabilityPoisonous As Double

	Private LastEdibleScore As Double
	Private LastPoisonousScore As Double

	Private LastDecision As Double

End Sub


'========================================================
' INITIALIZE
'========================================================

Public Sub Initialize

	IsLoaded = False

	LastPrediction = -1

	LastProbabilityEdible = 0
	LastProbabilityPoisonous = 0

	LastEdibleScore = 0
	LastPoisonousScore = 0

	LastDecision = 0

End Sub



Public Sub LoadModel(FileName As String) As Boolean

	Try

		IsLoaded = False

		Dim Parser As JSONParser
		Parser.Initialize(File.ReadString(File.DirAssets, FileName))

		Model = Parser.NextObject

		FeaturesInfo = Model.Get("features")
		Trees = Model.Get("trees")
		Classes = Model.Get("classes")
		EstimatorWeights = Model.Get("estimator_weights")

		NumOriginalFeatures = Model.Get("n_original_features")
		NumEncodedFeatures = Model.Get("n_encoded_features")

		Dim DeclaredEstimators As Int = Model.Get("n_estimators")

		' Actual number of exported trees
		NumEstimators = Trees.Size

		Log("------------------------------------")
		Log("AdaBoost JSON diagnostics")
		Log("Declared estimators: " & DeclaredEstimators)
		Log("Actual trees: " & Trees.Size)
		Log("Estimator weights: " & EstimatorWeights.Size)
		Log("------------------------------------")

		If FeaturesInfo.Size <> NumOriginalFeatures Then
			Log("ERROR: Number of original features is incorrect.")
			Return False
		End If

		If Classes.Size <> 2 Then
			Log("ERROR: Binary classification is required.")
			Return False
		End If

		If EstimatorWeights.Size < Trees.Size Then
			Log("ERROR: There are fewer weights than exported trees.")
			Return False
		End If

		If NumOriginalFeatures <= 0 Or NumEncodedFeatures <= 0 Then
			Log("ERROR: Invalid feature dimensions.")
			Return False
		End If

		If Trees.Size = 0 Then
			Log("ERROR: No trees found in JSON.")
			Return False
		End If

		IsLoaded = True

		Log("AdaBoost model loaded successfully.")
		Log("Number of active trees: " & NumEstimators)
		Log("Original features: " & NumOriginalFeatures)
		Log("Encoded features: " & NumEncodedFeatures)

		Return True

	Catch

		Log("ERROR loading model: " & LastException.Message)
		IsLoaded = False
		Return False

	End Try

End Sub


'========================================================
' ONE-HOT ENCODING
'========================================================

Private Sub EncodeInput(InputValues As List) As Double()

	If InputValues.Size <> NumOriginalFeatures Then

		Log("ERROR: Input must contain exactly " & NumOriginalFeatures & " values.")

		Return Null

	End If

	Dim Encoded(NumEncodedFeatures) As Double

	'--------------------------------------------
	' Encode each original feature
	'--------------------------------------------

	For i = 0 To FeaturesInfo.Size - 1

		Dim Feature As Map = FeaturesInfo.Get(i)

		Dim FeatureName As String = Feature.Get("name")

		Dim FillValue As String = Feature.Get("fill_value")

		Dim Categories As List = Feature.Get("categories")

		Dim Offset As Int = Feature.Get("offset")

		Dim InputValue As String = InputValues.Get(i)

		'----------------------------------------
		' Handle missing values
		'----------------------------------------

		If InputValue = "?" Or InputValue = "" Then

			InputValue = FillValue

		End If

		'----------------------------------------
		' One-Hot Encoding
		'----------------------------------------

		For j = 0 To Categories.Size - 1

			Dim Category As String = Categories.Get(j)

			If InputValue = Category Then

				If Offset + j >= 0 And Offset + j < NumEncodedFeatures Then

					Encoded(Offset + j) = 1

				End If

				Exit

			End If

		Next

	Next

	Return Encoded

End Sub


'========================================================
' PREDICT ONE DECISION TREE
'
' Returns:
'   0 = Edible
'   1 = Poisonous
'  -1 = Error
'
'========================================================

Private Sub PredictTree(Tree As Map, Encoded() As Double) As Int

	Dim LeftNodes As List = Tree.Get("left")

	Dim RightNodes As List = Tree.Get("right")

	Dim FeatureNodes As List = Tree.Get("feature")

	Dim ThresholdNodes As List = Tree.Get("threshold")

	Dim Values As List = Tree.Get("values")

	Dim Node As Int = 0

	'--------------------------------------------
	' Tree traversal
	'--------------------------------------------

	Do While Node >= 0 And Node < FeatureNodes.Size

		Dim FeatureIndex As Int = FeatureNodes.Get(Node)

		'----------------------------------------
		' Leaf node
		'----------------------------------------

		If FeatureIndex < 0 Then

			Dim LeafValues As List = Values.Get(Node)

			Dim Class0Value As Double = LeafValues.Get(0)

			Dim Class1Value As Double = LeafValues.Get(1)

			If Class1Value > Class0Value Then

				Return 1

			Else

				Return 0

			End If

		End If

		'----------------------------------------
		' Validate feature index
		'----------------------------------------

		If FeatureIndex >= Encoded.Length Then

			Log("ERROR: Invalid feature index.")

			Return -1

		End If

		'----------------------------------------
		' Read feature value
		'----------------------------------------

		Dim Threshold As Double = ThresholdNodes.Get(Node)

		Dim FeatureValue As Double = Encoded(FeatureIndex)

		'----------------------------------------
		' Follow tree branch
		'----------------------------------------

		If FeatureValue <= Threshold Then

			Node = LeftNodes.Get(Node)

		Else

			Node = RightNodes.Get(Node)

		End If

	Loop

	Log("ERROR: Invalid tree traversal.")

	Return -1

End Sub


'========================================================
' MAIN PREDICTION
'========================================================

Public Sub Predict(InputValues As List) As Int

	If IsLoaded = False Then

		Log("ERROR: AdaBoost model is not loaded.")

		Return -1

	End If

	Try

		'--------------------------------------------
		' Reset previous results
		'--------------------------------------------

		LastPrediction = -1

		LastProbabilityEdible = 0

		LastProbabilityPoisonous = 0

		LastEdibleScore = 0

		LastPoisonousScore = 0

		LastDecision = 0

		'--------------------------------------------
		' Encode input
		'--------------------------------------------

		Dim Encoded() As Double = EncodeInput(InputValues)

		If Encoded = Null Then

			Return -1

		End If

		'--------------------------------------------
		' Weighted voting
		'--------------------------------------------

		Dim Scores(2) As Double

		Dim TotalWeight As Double = 0

		For i = 0 To Trees.Size - 1

			Dim Tree As Map = Trees.Get(i)

			Dim PredictedClass As Int

			PredictedClass = PredictTree(Tree, Encoded)

			If PredictedClass < 0 Or PredictedClass > 1 Then

				Log("ERROR: Tree prediction failed at tree " & i)

				Return -1

			End If

			Dim Weight As Double = EstimatorWeights.Get(i)

			Scores(PredictedClass) = Scores(PredictedClass) + Weight

			TotalWeight = TotalWeight + Weight

		Next

		'--------------------------------------------
		' Validate total weight
		'--------------------------------------------

		If TotalWeight <= 0 Then

			Log("ERROR: Invalid total estimator weight.")

			Return -1

		End If

		'--------------------------------------------
		' Store weighted scores
		'--------------------------------------------

		LastEdibleScore = Scores(0)

		LastPoisonousScore = Scores(1)

		'--------------------------------------------
		' SAMME decision function
		'
		' Decision = (Score1 - Score0) / TotalWeight
		'--------------------------------------------

		LastDecision = (Scores(1) - Scores(0)) / TotalWeight

		'--------------------------------------------
		' SAMME binary probabilities
		'
		' P(class 1) = sigmoid(2 * decision)
		' P(class 0) = 1 - P(class 1)
		'--------------------------------------------

		LastProbabilityPoisonous = Sigmoid(2 * LastDecision)

		LastProbabilityEdible = 1 - LastProbabilityPoisonous

		'--------------------------------------------
		' Final predicted class
		'--------------------------------------------

		If Scores(1) > Scores(0) Then

			LastPrediction = 1

		Else

			LastPrediction = 0

		End If

		'--------------------------------------------
		' Display results
		'--------------------------------------------

		Log("====================================")

		Log("AdaBoost Prediction Results")

		Log("====================================")

		Log("Predicted class: " & LastPrediction)

		If LastPrediction = 0 Then

			Log("Predicted label: Edible")

		Else

			Log("Predicted label: Poisonous")

		End If

		Log("Edible weighted vote: " & LastEdibleScore)

		Log("Poisonous weighted vote: " & LastPoisonousScore)

		Log("Total weight: " & TotalWeight)

		Log("Decision function: " & LastDecision)

		Log("Probability Edible: " & LastProbabilityEdible)

		Log("Probability Poisonous: " & LastProbabilityPoisonous)

		Log("====================================")

		Return LastPrediction

	Catch

		Log("PREDICTION ERROR: " & LastException.Message)

		LastPrediction = -1

		Return -1

	End Try

End Sub


'========================================================
' SIGMOID FUNCTION
' Numerically stable implementation
'========================================================

Private Sub Sigmoid(X As Double) As Double

	If X >= 0 Then

		Dim E As Double = Power(2.718281828459045, -X)

		Return 1 / (1 + E)

	Else

		Dim E As Double = Power(2.718281828459045, X)

		Return E / (1 + E)

	End If

End Sub


'========================================================
' GET PREDICTION RESULTS
'========================================================

Public Sub GetProbabilityEdible As Double

	Return LastProbabilityEdible

End Sub


Public Sub GetProbabilityPoisonous As Double

	Return LastProbabilityPoisonous

End Sub


Public Sub GetEdibleScore As Double

	Return LastEdibleScore

End Sub


Public Sub GetPoisonousScore As Double

	Return LastPoisonousScore

End Sub


Public Sub GetDecisionFunction As Double

	Return LastDecision

End Sub


Public Sub GetPredictedClass As Int

	Return LastPrediction

End Sub


Public Sub GetPredictedLabel As String

	If LastPrediction = 0 Then

		Return "Edible"

	Else If LastPrediction = 1 Then

		Return "Poisonous"

	Else

		Return "Unknown"

	End If

End Sub


'========================================================
' MODEL INFORMATION
'========================================================

Public Sub IsModelLoaded As Boolean

	Return IsLoaded

End Sub


Public Sub GetNumberOfTrees As Int

	Return NumEstimators

End Sub


Public Sub GetNumberOfOriginalFeatures As Int

	Return NumOriginalFeatures

End Sub


Public Sub GetNumberOfEncodedFeatures As Int

	Return NumEncodedFeatures

End Sub


'========================================================
' END OF MODULE
'========================================================
