B4A=true
Group=Default Group
ModulesStructureVersion=1
Type=StaticCode
Version=13.3
@EndOfDesignText@

'========================================================
' ANNModel.bas
'
' Offline Artificial Neural Network
' Mushroom Edible / Poisonous Classification
'
' B4A 13.30
'
' Class 0 = Edible
' Class 1 = Poisonous
'
' Input:
'   22 categorical features
'
' Model:
'   OneHotEncoder
'   StandardScaler(with_mean=False)
'   MLPClassifier
'
'========================================================

Sub Process_Globals

	Private Model As Map

	Private FeaturesInfo As List
	Private LayerSizes As List
	Private Coefs As List
	Private Intercepts As List
	Private Classes As List

	Private ScalerScale As List

	Private NumOriginalFeatures As Int
	Private NumEncodedFeatures As Int
	Private NumLayers As Int

	Private HiddenActivation As String
	Private OutputActivation As String

	Private IsLoaded As Boolean = False

	Private LastPrediction As Int = -1

	Private LastProbabilityEdible As Double = 0
	Private LastProbabilityPoisonous As Double = 0

End Sub


'========================================================
' INITIALIZE
'========================================================

Public Sub Initialize

	IsLoaded = False

	LastPrediction = -1

	LastProbabilityEdible = 0
	LastProbabilityPoisonous = 0

End Sub


'========================================================
' LOAD ANN MODEL FROM JSON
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

		LayerSizes = Model.Get("layer_sizes")

		Coefs = Model.Get("coefs")

		Intercepts = Model.Get("intercepts")

		Classes = Model.Get("classes")

		ScalerScale = Model.Get("scaler_scale")

		NumOriginalFeatures = Model.Get("n_original_features")

		NumEncodedFeatures = Model.Get("n_encoded_features")

		NumLayers = Model.Get("n_layers")

		HiddenActivation = Model.Get("activation")

		OutputActivation = Model.Get("output_activation")

		'--------------------------------------------
		' Validate model
		'--------------------------------------------

		If Model.Get("model_type") <> "ANN" Then

			Log("ERROR: Invalid model type.")

			Return False

		End If

		If FeaturesInfo.Size <> NumOriginalFeatures Then

			Log("ERROR: Incorrect number of original features.")

			Return False

		End If

		If NumOriginalFeatures <> 22 Then

			Log("ERROR: Expected 22 original features.")

			Return False

		End If

		If ScalerScale.Size <> NumEncodedFeatures Then

			Log("ERROR: Scaler dimension mismatch.")

			Return False

		End If

		If LayerSizes.Size <> NumLayers Then

			Log("ERROR: Invalid layer dimensions.")

			Return False

		End If

		If Coefs.Size <> NumLayers - 1 Then

			Log("ERROR: Invalid number of weight matrices.")

			Return False

		End If

		If Intercepts.Size <> NumLayers - 1 Then

			Log("ERROR: Invalid number of bias vectors.")

			Return False

		End If

		If Classes.Size <> 2 Then

			Log("ERROR: Binary classification is required.")

			Return False

		End If

		If Classes.Get(0) <> 0 Or Classes.Get(1) <> 1 Then

			Log("ERROR: Expected classes [0, 1].")

			Return False

		End If

		If OutputActivation <> "logistic" Then

			Log("ERROR: Unsupported output activation.")

			Return False

		End If

		If HiddenActivation <> "relu" And _
           HiddenActivation <> "tanh" And _
           HiddenActivation <> "logistic" And _
           HiddenActivation <> "identity" Then

			Log("ERROR: Unsupported hidden activation: " & HiddenActivation)

			Return False

		End If

		If LayerSizes.Get(0) <> NumEncodedFeatures Then

			Log("ERROR: ANN input layer dimension mismatch.")

			Return False

		End If

		If LayerSizes.Get(NumLayers - 1) <> 1 Then

			Log("ERROR: Expected one output neuron for binary classification.")

			Return False

		End If

		'--------------------------------------------
		' Check weight and bias dimensions
		'--------------------------------------------

		For i = 0 To NumLayers - 2

			Dim WeightMatrix As List = Coefs.Get(i)

			Dim BiasVector As List = Intercepts.Get(i)

			Dim ExpectedInput As Int = LayerSizes.Get(i)

			Dim ExpectedOutput As Int = LayerSizes.Get(i + 1)

			If WeightMatrix.Size <> ExpectedInput Then

				Log("ERROR: Weight matrix row mismatch at layer " & i)

				Return False

			End If

			If BiasVector.Size <> ExpectedOutput Then

				Log("ERROR: Bias vector size mismatch at layer " & i)

				Return False

			End If

			For j = 0 To WeightMatrix.Size - 1

				Dim WeightRow As List = WeightMatrix.Get(j)

				If WeightRow.Size <> ExpectedOutput Then

					Log("ERROR: Weight matrix column mismatch at layer " & i)

					Return False

				End If

			Next

		Next

		'--------------------------------------------
		' Model successfully loaded
		'--------------------------------------------

		IsLoaded = True

		Log("====================================")

		Log("ANN model loaded successfully.")

		Log("Original features: " & NumOriginalFeatures)

		Log("Encoded features: " & NumEncodedFeatures)

		Log("Number of layers: " & NumLayers)

		Log("Hidden activation: " & HiddenActivation)

		Log("Output activation: " & OutputActivation)

		Log("ANN architecture:")

		For i = 0 To LayerSizes.Size - 1

			Log("Layer " & i & ": " & LayerSizes.Get(i) & " neurons")

		Next

		Log("====================================")

		Return True

	Catch

		Log("ERROR loading ANN model: " & LastException.Message)

		IsLoaded = False

		Return False

	End Try

End Sub


'========================================================
' ONE-HOT ENCODING + STANDARD SCALING
'
' StandardScaler(with_mean=False):
'
' X_scaled = X_encoded / scale_
'
'========================================================

Private Sub EncodeInput(InputValues As List) As Double()

	If InputValues.Size <> NumOriginalFeatures Then

		Log("ERROR: Input must contain exactly " & NumOriginalFeatures & " values.")

		Return Null

	End If

	Dim Encoded(NumEncodedFeatures) As Double

	'--------------------------------------------
	' One-Hot Encoding
	'--------------------------------------------

	For i = 0 To FeaturesInfo.Size - 1

		Dim Feature As Map = FeaturesInfo.Get(i)

		Dim FillValue As String = Feature.Get("fill_value")

		Dim Categories As List = Feature.Get("categories")

		Dim Offset As Int = Feature.Get("offset")

		Dim InputValue As String = InputValues.Get(i)

		' Handle missing values
		If InputValue = "?" Or InputValue = "" Then

			InputValue = FillValue

		End If

		' Encode category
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

	'--------------------------------------------
	' StandardScaler(with_mean=False)
	'--------------------------------------------

	For i = 0 To NumEncodedFeatures - 1

		Dim ScaleValue As Double = ScalerScale.Get(i)

		If ScaleValue = 0 Then

			Log("ERROR: Invalid scaler value.")

			Return Null

		End If

		Encoded(i) = Encoded(i) / ScaleValue

	Next

	Return Encoded

End Sub


'========================================================
' SIGMOID FUNCTION
' Numerically stable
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
' APPLY HIDDEN ACTIVATION
'========================================================

Private Sub ApplyActivation(X As Double) As Double

	Select HiddenActivation

		Case "relu"

			If X > 0 Then

				Return X

			Else

				Return 0

			End If

		Case "tanh"

			Return 2 * Sigmoid(2 * X) - 1

		Case "logistic"

			Return Sigmoid(X)

		Case "identity"

			Return X

		Case Else

			Return X

	End Select

End Sub


'========================================================
' ANN FORWARD PROPAGATION
'
' Input:
'   Scaled One-Hot vector
'
' Output:
'   Probability of class 1 (Poisonous)
'
'========================================================

Private Sub ForwardPropagation(InputVector() As Double) As Double

	Dim Current() As Double

	Current = InputVector

	'--------------------------------------------
	' Process all neural network layers
	'--------------------------------------------

	For LayerIndex = 0 To NumLayers - 2

		Dim WeightMatrix As List = Coefs.Get(LayerIndex)

		Dim BiasVector As List = Intercepts.Get(LayerIndex)

		Dim InputSize As Int = LayerSizes.Get(LayerIndex)

		Dim OutputSize As Int = LayerSizes.Get(LayerIndex + 1)

		Dim NextActivation(OutputSize) As Double

		'----------------------------------------
		' Weighted sum
		'
		' z[j] = bias[j] + sum(a[i] * W[i][j])
		'----------------------------------------

		For j = 0 To OutputSize - 1

			Dim Sum As Double = BiasVector.Get(j)

			For i = 0 To InputSize - 1

				Dim WeightRow As List = WeightMatrix.Get(i)

				Dim Weight As Double = WeightRow.Get(j)

				Sum = Sum + Current(i) * Weight

			Next

			'------------------------------------
			' Hidden or output layer
			'------------------------------------

			If LayerIndex < NumLayers - 2 Then

				NextActivation(j) = ApplyActivation(Sum)

			Else

				' Binary MLPClassifier output
				NextActivation(j) = Sigmoid(Sum)

			End If

		Next

		Current = NextActivation

	Next

	Return Current(0)

End Sub


'========================================================
' MAIN PREDICTION
'========================================================

Public Sub Predict(InputValues As List) As Int

	If IsLoaded = False Then

		Log("ERROR: ANN model is not loaded.")

		Return -1

	End If

	Try

		LastPrediction = -1

		LastProbabilityEdible = 0

		LastProbabilityPoisonous = 0

		'--------------------------------------------
		' Encode and scale input
		'--------------------------------------------

		Dim Encoded() As Double = EncodeInput(InputValues)

		If Encoded = Null Then

			Return -1

		End If

		'--------------------------------------------
		' Forward propagation
		'--------------------------------------------

		LastProbabilityPoisonous = ForwardPropagation(Encoded)

		LastProbabilityEdible = 1 - LastProbabilityPoisonous

		'--------------------------------------------
		' Classification
		'--------------------------------------------

		If LastProbabilityPoisonous >= 0.5 Then

			LastPrediction = 1

		Else

			LastPrediction = 0

		End If

		'--------------------------------------------
		' Display results
		'--------------------------------------------

		Log("====================================")

		Log("ANN Prediction Results")

		Log("====================================")

		Log("Predicted class: " & LastPrediction)

		If LastPrediction = 0 Then

			Log("Predicted label: Edible")

		Else

			Log("Predicted label: Poisonous")

		End If

		Log("Probability Edible: " & LastProbabilityEdible)

		Log("Probability Poisonous: " & LastProbabilityPoisonous)

		Log("====================================")

		Return LastPrediction

	Catch

		Log("ANN prediction error: " & LastException.Message)

		LastPrediction = -1

		Return -1

	End Try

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


Public Sub GetNumberOfOriginalFeatures As Int

	Return NumOriginalFeatures

End Sub


Public Sub GetNumberOfEncodedFeatures As Int

	Return NumEncodedFeatures

End Sub


Public Sub GetNumberOfLayers As Int

	Return NumLayers

End Sub


'========================================================
' END OF MODULE
'========================================================
