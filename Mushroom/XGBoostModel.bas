B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.3
@EndOfDesignText@

'========================================================
' XGBoostModel.bas
'
' Offline XGBoost Binary Classification
' Mushroom Edible / Poisonous
'
' B4A 13.30
'
' Class 0 = Edible
' Class 1 = Poisonous
'
' Input:
'   22 categorical features
'
' Output:
'   Predicted class
'   Probability Edible
'   Probability Poisonous
'
' JSON:
'   xgboost_mushroom.json
'========================================================

Sub Process_Globals

	Private Model As Map

	Private FeaturesInfo As List
	Private Trees As List
	Private Classes As List

	Private NumOriginalFeatures As Int
	Private NumEncodedFeatures As Int
	Private NumEstimators As Int

	Private BaseMargin As Double
	Private ZeroIsMissing As Boolean

	Private IsLoaded As Boolean = False

	Private LastPrediction As Int = -1

	Private LastProbabilityEdible As Double = 0
	Private LastProbabilityPoisonous As Double = 0

	Private LastRawMargin As Double = 0

End Sub


'========================================================
' INITIALIZE
'========================================================

Public Sub Initialize

	IsLoaded = False

	LastPrediction = -1

	LastProbabilityEdible = 0
	LastProbabilityPoisonous = 0

	LastRawMargin = 0

End Sub


'========================================================
' LOAD JSON MODEL
'========================================================

Public Sub LoadModel(FileName As String) As Boolean

	Try

		IsLoaded = False

		Dim Parser As JSONParser

		Parser.Initialize(File.ReadString(File.DirAssets, FileName))

		Model = Parser.NextObject

		'--------------------------------------------
		' Read model information
		'--------------------------------------------

		FeaturesInfo = Model.Get("features")

		Trees = Model.Get("trees")

		Classes = Model.Get("classes")

		NumOriginalFeatures = Model.Get("n_original_features")

		NumEncodedFeatures = Model.Get("n_encoded_features")

		NumEstimators = Model.Get("n_estimators")

		BaseMargin = Model.Get("base_margin")

		ZeroIsMissing = Model.Get("zero_is_missing")

		'--------------------------------------------
		' Validate model
		'--------------------------------------------

		If Model.Get("objective") <> "binary:logistic" Then

			Log("ERROR: Unsupported XGBoost objective.")

			Return False

		End If

		If FeaturesInfo.Size <> NumOriginalFeatures Then

			Log("ERROR: Incorrect number of original features.")

			Return False

		End If

		If Classes.Size <> 2 Then

			Log("ERROR: Binary classification is required.")

			Return False

		End If

		If Trees.Size <> NumEstimators Then

			Log("ERROR: Number of trees is incorrect.")

			Return False

		End If

		If NumOriginalFeatures <> 22 Then

			Log("ERROR: Expected 22 original features.")

			Return False

		End If

		If NumEncodedFeatures <= 0 Or NumEstimators <= 0 Then

			Log("ERROR: Invalid model dimensions.")

			Return False

		End If

		IsLoaded = True

		Log("====================================")

		Log("XGBoost model loaded successfully.")

		Log("Number of trees: " & NumEstimators)

		Log("Original features: " & NumOriginalFeatures)

		Log("Encoded features: " & NumEncodedFeatures)

		Log("Base margin: " & BaseMargin)

		Log("Zero is missing: " & ZeroIsMissing)

		Log("====================================")

		Return True

	Catch

		Log("ERROR loading XGBoost model: " & LastException.Message)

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
	' Encode original categorical features
	'--------------------------------------------

	For i = 0 To FeaturesInfo.Size - 1

		Dim Feature As Map = FeaturesInfo.Get(i)

		Dim FeatureName As String = Feature.Get("name")

		Dim FillValue As String = Feature.Get("fill_value")

		Dim Categories As List = Feature.Get("categories")

		Dim Offset As Int = Feature.Get("offset")

		Dim InputValue As String = InputValues.Get(i)

		'----------------------------------------
		' Handle missing input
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

				Dim EncodedIndex As Int = Offset + j

				If EncodedIndex >= 0 And EncodedIndex < NumEncodedFeatures Then

					Encoded(EncodedIndex) = 1

				End If

				Exit

			End If

		Next

	Next

	Return Encoded

End Sub


'========================================================
' PREDICT ONE XGBOOST TREE
'
' Returns the numerical leaf value.
'
' XGBoost split rule:
'   value < threshold  -> yes / left
'   otherwise          -> no / right
'
' Sparse input:
'   zero -> missing child
'========================================================

Private Sub PredictTree(Tree As Map, Encoded() As Double) As Double

	Dim LeftNodes As List = Tree.Get("left")

	Dim RightNodes As List = Tree.Get("right")

	Dim MissingNodes As List = Tree.Get("missing")

	Dim FeatureNodes As List = Tree.Get("feature")

	Dim ThresholdNodes As List = Tree.Get("threshold")

	Dim LeafValues As List = Tree.Get("leaf")

	Dim Node As Int = 0

	Do While Node >= 0 And Node < FeatureNodes.Size

		Dim FeatureIndex As Int = FeatureNodes.Get(Node)

		'----------------------------------------
		' Leaf node
		'----------------------------------------

		If FeatureIndex < 0 Then

			Return LeafValues.Get(Node)

		End If

		'----------------------------------------
		' Validate feature index
		'----------------------------------------

		If FeatureIndex >= Encoded.Length Then

			Log("ERROR: Invalid feature index in XGBoost tree.")

			Return 0

		End If

		'----------------------------------------
		' Get feature value
		'----------------------------------------

		Dim FeatureValue As Double = Encoded(FeatureIndex)

		Dim Threshold As Double = ThresholdNodes.Get(Node)

		'----------------------------------------
		' Sparse input:
		' zero values follow missing branch
		'----------------------------------------

		If ZeroIsMissing And FeatureValue = 0 Then

			Node = MissingNodes.Get(Node)

		Else

			If FeatureValue < Threshold Then

				Node = LeftNodes.Get(Node)

			Else

				Node = RightNodes.Get(Node)

			End If

		End If

	Loop

	Log("ERROR: Invalid XGBoost tree traversal.")

	Return 0

End Sub


'========================================================
' SIGMOID FUNCTION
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
' MAIN PREDICTION
'========================================================

Public Sub Predict(InputValues As List) As Int

	If IsLoaded = False Then

		Log("ERROR: XGBoost model is not loaded.")

		Return -1

	End If

	Try

		LastPrediction = -1

		LastProbabilityEdible = 0

		LastProbabilityPoisonous = 0

		LastRawMargin = 0

		'--------------------------------------------
		' Encode input
		'--------------------------------------------

		Dim Encoded() As Double = EncodeInput(InputValues)

		If Encoded = Null Then

			Return -1

		End If

		'--------------------------------------------
		' Initialize raw margin
		'--------------------------------------------

		Dim Margin As Double = BaseMargin

		'--------------------------------------------
		' Add output of all trees
		'--------------------------------------------

		For i = 0 To Trees.Size - 1

			Dim Tree As Map = Trees.Get(i)

			Dim TreeOutput As Double

			TreeOutput = PredictTree(Tree, Encoded)

			Margin = Margin + TreeOutput

		Next

		LastRawMargin = Margin

		'--------------------------------------------
		' Convert raw margin to probability
		'
		' XGBoost binary:logistic
		'--------------------------------------------

		LastProbabilityPoisonous = Sigmoid(Margin)

		LastProbabilityEdible = 1 - LastProbabilityPoisonous

		'--------------------------------------------
		' Final class
		'--------------------------------------------

		If LastProbabilityPoisonous > 0.5 Then

			LastPrediction = 1

		Else

			LastPrediction = 0

		End If

		'--------------------------------------------
		' Print results
		'--------------------------------------------

		Log("====================================")

		Log("XGBoost Prediction Results")

		Log("====================================")

		Log("Predicted class: " & LastPrediction)

		If LastPrediction = 0 Then

			Log("Predicted label: Edible")

		Else

			Log("Predicted label: Poisonous")

		End If

		Log("Raw margin: " & LastRawMargin)

		Log("Probability Edible: " & LastProbabilityEdible)

		Log("Probability Poisonous: " & LastProbabilityPoisonous)

		Log("====================================")

		Return LastPrediction

	Catch

		Log("XGBoost prediction error: " & LastException.Message)

		LastPrediction = -1

		Return -1

	End Try

End Sub


'========================================================
' GET RESULTS
'========================================================

Public Sub GetProbabilityEdible As Double

	Return LastProbabilityEdible

End Sub


Public Sub GetProbabilityPoisonous As Double

	Return LastProbabilityPoisonous

End Sub


Public Sub GetRawMargin As Double

	Return LastRawMargin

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
