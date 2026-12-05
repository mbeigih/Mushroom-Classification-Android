package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class annmodel {
private static annmodel mostCurrent = new annmodel();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.collections.Map _model = null;
public static anywheresoftware.b4a.objects.collections.List _featuresinfo = null;
public static anywheresoftware.b4a.objects.collections.List _layersizes = null;
public static anywheresoftware.b4a.objects.collections.List _coefs = null;
public static anywheresoftware.b4a.objects.collections.List _intercepts = null;
public static anywheresoftware.b4a.objects.collections.List _classes = null;
public static anywheresoftware.b4a.objects.collections.List _scalerscale = null;
public static int _numoriginalfeatures = 0;
public static int _numencodedfeatures = 0;
public static int _numlayers = 0;
public static String _hiddenactivation = "";
public static String _outputactivation = "";
public static boolean _isloaded = false;
public static int _lastprediction = 0;
public static double _lastprobabilityedible = 0;
public static double _lastprobabilitypoisonous = 0;
public b4a.example.main _main = null;
public b4a.example.rfmodel _rfmodel = null;
public b4a.example.svmmodel _svmmodel = null;
public b4a.example.adaboostmodel _adaboostmodel = null;
public b4a.example.xgboostmodel _xgboostmodel = null;
public static double  _applyactivation(anywheresoftware.b4a.BA _ba,double _x) throws Exception{
 //BA.debugLineNum = 432;BA.debugLine="Private Sub ApplyActivation(X As Double) As Double";
 //BA.debugLineNum = 434;BA.debugLine="Select HiddenActivation";
switch (BA.switchObjectToInt(_hiddenactivation,"relu","tanh","logistic","identity")) {
case 0: {
 //BA.debugLineNum = 438;BA.debugLine="If X > 0 Then";
if (_x>0) { 
 //BA.debugLineNum = 440;BA.debugLine="Return X";
if (true) return _x;
 }else {
 //BA.debugLineNum = 444;BA.debugLine="Return 0";
if (true) return 0;
 };
 break; }
case 1: {
 //BA.debugLineNum = 450;BA.debugLine="Return 2 * Sigmoid(2 * X) - 1";
if (true) return 2*_sigmoid(_ba,2*_x)-1;
 break; }
case 2: {
 //BA.debugLineNum = 454;BA.debugLine="Return Sigmoid(X)";
if (true) return _sigmoid(_ba,_x);
 break; }
case 3: {
 //BA.debugLineNum = 458;BA.debugLine="Return X";
if (true) return _x;
 break; }
default: {
 //BA.debugLineNum = 462;BA.debugLine="Return X";
if (true) return _x;
 break; }
}
;
 //BA.debugLineNum = 466;BA.debugLine="End Sub";
return 0;
}
public static double[]  _encodeinput(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _encoded = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _feature = null;
String _fillvalue = "";
anywheresoftware.b4a.objects.collections.List _categories = null;
int _offset = 0;
String _inputvalue = "";
int _j = 0;
String _category = "";
int _encodedindex = 0;
double _scalevalue = 0;
 //BA.debugLineNum = 321;BA.debugLine="Private Sub EncodeInput(InputValues As List) As Do";
 //BA.debugLineNum = 323;BA.debugLine="If InputValues.Size <> NumOriginalFeatures Then";
if (_inputvalues.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 325;BA.debugLine="Log(\"ERROR: Input must contain exactly \" & NumOr";
anywheresoftware.b4a.keywords.Common.LogImpl("84128772","ERROR: Input must contain exactly "+BA.NumberToString(_numoriginalfeatures)+" values.",0);
 //BA.debugLineNum = 327;BA.debugLine="Return Null";
if (true) return (double[])(anywheresoftware.b4a.keywords.Common.Null);
 };
 //BA.debugLineNum = 331;BA.debugLine="Dim Encoded(NumEncodedFeatures) As Double";
_encoded = new double[_numencodedfeatures];
;
 //BA.debugLineNum = 337;BA.debugLine="For i = 0 To FeaturesInfo.Size - 1";
{
final int step6 = 1;
final int limit6 = (int) (_featuresinfo.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 339;BA.debugLine="Dim Feature As Map = FeaturesInfo.Get(i)";
_feature = new anywheresoftware.b4a.objects.collections.Map();
_feature = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_featuresinfo.Get(_i)));
 //BA.debugLineNum = 341;BA.debugLine="Dim FillValue As String = Feature.Get(\"fill_valu";
_fillvalue = BA.ObjectToString(_feature.Get((Object)("fill_value")));
 //BA.debugLineNum = 343;BA.debugLine="Dim Categories As List = Feature.Get(\"categories";
_categories = new anywheresoftware.b4a.objects.collections.List();
_categories = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_feature.Get((Object)("categories"))));
 //BA.debugLineNum = 345;BA.debugLine="Dim Offset As Int = Feature.Get(\"offset\")";
_offset = (int)(BA.ObjectToNumber(_feature.Get((Object)("offset"))));
 //BA.debugLineNum = 347;BA.debugLine="Dim InputValue As String = InputValues.Get(i)";
_inputvalue = BA.ObjectToString(_inputvalues.Get(_i));
 //BA.debugLineNum = 350;BA.debugLine="If InputValue = \"?\" Or InputValue = \"\" Then";
if ((_inputvalue).equals("?") || (_inputvalue).equals("")) { 
 //BA.debugLineNum = 352;BA.debugLine="InputValue = FillValue";
_inputvalue = _fillvalue;
 };
 //BA.debugLineNum = 357;BA.debugLine="For j = 0 To Categories.Size - 1";
{
final int step15 = 1;
final int limit15 = (int) (_categories.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit15 ;_j = _j + step15 ) {
 //BA.debugLineNum = 359;BA.debugLine="Dim Category As String = Categories.Get(j)";
_category = BA.ObjectToString(_categories.Get(_j));
 //BA.debugLineNum = 361;BA.debugLine="If InputValue = Category Then";
if ((_inputvalue).equals(_category)) { 
 //BA.debugLineNum = 363;BA.debugLine="Dim EncodedIndex As Int = Offset + j";
_encodedindex = (int) (_offset+_j);
 //BA.debugLineNum = 365;BA.debugLine="If EncodedIndex >= 0 And EncodedIndex < NumEnc";
if (_encodedindex>=0 && _encodedindex<_numencodedfeatures) { 
 //BA.debugLineNum = 367;BA.debugLine="Encoded(EncodedIndex) = 1";
_encoded[_encodedindex] = 1;
 };
 //BA.debugLineNum = 371;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 }
};
 //BA.debugLineNum = 383;BA.debugLine="For i = 0 To NumEncodedFeatures - 1";
{
final int step26 = 1;
final int limit26 = (int) (_numencodedfeatures-1);
_i = (int) (0) ;
for (;_i <= limit26 ;_i = _i + step26 ) {
 //BA.debugLineNum = 385;BA.debugLine="Dim ScaleValue As Double = ScalerScale.Get(i)";
_scalevalue = (double)(BA.ObjectToNumber(_scalerscale.Get(_i)));
 //BA.debugLineNum = 387;BA.debugLine="If ScaleValue = 0 Then";
if (_scalevalue==0) { 
 //BA.debugLineNum = 389;BA.debugLine="Log(\"ERROR: Invalid scaler value.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84128836","ERROR: Invalid scaler value.",0);
 //BA.debugLineNum = 391;BA.debugLine="Return Null";
if (true) return (double[])(anywheresoftware.b4a.keywords.Common.Null);
 };
 //BA.debugLineNum = 395;BA.debugLine="Encoded(i) = Encoded(i) / ScaleValue";
_encoded[_i] = _encoded[_i]/(double)_scalevalue;
 }
};
 //BA.debugLineNum = 399;BA.debugLine="Return Encoded";
if (true) return _encoded;
 //BA.debugLineNum = 401;BA.debugLine="End Sub";
return null;
}
public static double  _forwardpropagation(anywheresoftware.b4a.BA _ba,double[] _inputvector) throws Exception{
double[] _current = null;
int _layerindex = 0;
anywheresoftware.b4a.objects.collections.List _weightmatrix = null;
anywheresoftware.b4a.objects.collections.List _biasvector = null;
int _inputsize = 0;
int _outputsize = 0;
double[] _nextactivation = null;
int _j = 0;
double _sum = 0;
int _i = 0;
anywheresoftware.b4a.objects.collections.List _weightrow = null;
double _weight = 0;
 //BA.debugLineNum = 480;BA.debugLine="Private Sub ForwardPropagation(InputVector() As Do";
 //BA.debugLineNum = 482;BA.debugLine="Dim Current() As Double";
_current = new double[(int) (0)];
;
 //BA.debugLineNum = 484;BA.debugLine="Current = InputVector";
_current = _inputvector;
 //BA.debugLineNum = 490;BA.debugLine="For LayerIndex = 0 To NumLayers - 2";
{
final int step3 = 1;
final int limit3 = (int) (_numlayers-2);
_layerindex = (int) (0) ;
for (;_layerindex <= limit3 ;_layerindex = _layerindex + step3 ) {
 //BA.debugLineNum = 492;BA.debugLine="Dim WeightMatrix As List = Coefs.Get(LayerIndex)";
_weightmatrix = new anywheresoftware.b4a.objects.collections.List();
_weightmatrix = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_coefs.Get(_layerindex)));
 //BA.debugLineNum = 494;BA.debugLine="Dim BiasVector As List = Intercepts.Get(LayerInd";
_biasvector = new anywheresoftware.b4a.objects.collections.List();
_biasvector = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_intercepts.Get(_layerindex)));
 //BA.debugLineNum = 496;BA.debugLine="Dim InputSize As Int = LayerSizes.Get(LayerIndex";
_inputsize = (int)(BA.ObjectToNumber(_layersizes.Get(_layerindex)));
 //BA.debugLineNum = 498;BA.debugLine="Dim OutputSize As Int = LayerSizes.Get(LayerInde";
_outputsize = (int)(BA.ObjectToNumber(_layersizes.Get((int) (_layerindex+1))));
 //BA.debugLineNum = 500;BA.debugLine="Dim NextActivation(OutputSize) As Double";
_nextactivation = new double[_outputsize];
;
 //BA.debugLineNum = 508;BA.debugLine="For j = 0 To OutputSize - 1";
{
final int step9 = 1;
final int limit9 = (int) (_outputsize-1);
_j = (int) (0) ;
for (;_j <= limit9 ;_j = _j + step9 ) {
 //BA.debugLineNum = 510;BA.debugLine="Dim Sum As Double = BiasVector.Get(j)";
_sum = (double)(BA.ObjectToNumber(_biasvector.Get(_j)));
 //BA.debugLineNum = 512;BA.debugLine="For i = 0 To InputSize - 1";
{
final int step11 = 1;
final int limit11 = (int) (_inputsize-1);
_i = (int) (0) ;
for (;_i <= limit11 ;_i = _i + step11 ) {
 //BA.debugLineNum = 514;BA.debugLine="Dim WeightRow As List = WeightMatrix.Get(i)";
_weightrow = new anywheresoftware.b4a.objects.collections.List();
_weightrow = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_weightmatrix.Get(_i)));
 //BA.debugLineNum = 516;BA.debugLine="Dim Weight As Double = WeightRow.Get(j)";
_weight = (double)(BA.ObjectToNumber(_weightrow.Get(_j)));
 //BA.debugLineNum = 518;BA.debugLine="Sum = Sum + Current(i) * Weight";
_sum = _sum+_current[_i]*_weight;
 }
};
 //BA.debugLineNum = 526;BA.debugLine="If LayerIndex < NumLayers - 2 Then";
if (_layerindex<_numlayers-2) { 
 //BA.debugLineNum = 528;BA.debugLine="NextActivation(j) = ApplyActivation(Sum)";
_nextactivation[_j] = _applyactivation(_ba,_sum);
 }else {
 //BA.debugLineNum = 533;BA.debugLine="NextActivation(j) = Sigmoid(Sum)";
_nextactivation[_j] = _sigmoid(_ba,_sum);
 };
 }
};
 //BA.debugLineNum = 539;BA.debugLine="Current = NextActivation";
_current = _nextactivation;
 }
};
 //BA.debugLineNum = 543;BA.debugLine="Return Current(0)";
if (true) return _current[(int) (0)];
 //BA.debugLineNum = 545;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberofencodedfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 709;BA.debugLine="Public Sub GetNumberOfEncodedFeatures As Int";
 //BA.debugLineNum = 711;BA.debugLine="Return NumEncodedFeatures";
if (true) return _numencodedfeatures;
 //BA.debugLineNum = 713;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoflayers(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 716;BA.debugLine="Public Sub GetNumberOfLayers As Int";
 //BA.debugLineNum = 718;BA.debugLine="Return NumLayers";
if (true) return _numlayers;
 //BA.debugLineNum = 720;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoforiginalfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 702;BA.debugLine="Public Sub GetNumberOfOriginalFeatures As Int";
 //BA.debugLineNum = 704;BA.debugLine="Return NumOriginalFeatures";
if (true) return _numoriginalfeatures;
 //BA.debugLineNum = 706;BA.debugLine="End Sub";
return 0;
}
public static int  _getpredictedclass(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 665;BA.debugLine="Public Sub GetPredictedClass As Int";
 //BA.debugLineNum = 667;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 //BA.debugLineNum = 669;BA.debugLine="End Sub";
return 0;
}
public static String  _getpredictedlabel(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 672;BA.debugLine="Public Sub GetPredictedLabel As String";
 //BA.debugLineNum = 674;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 676;BA.debugLine="Return \"Edible\"";
if (true) return "Edible";
 }else if(_lastprediction==1) { 
 //BA.debugLineNum = 680;BA.debugLine="Return \"Poisonous\"";
if (true) return "Poisonous";
 }else {
 //BA.debugLineNum = 684;BA.debugLine="Return \"Unknown\"";
if (true) return "Unknown";
 };
 //BA.debugLineNum = 688;BA.debugLine="End Sub";
return "";
}
public static double  _getprobabilityedible(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 651;BA.debugLine="Public Sub GetProbabilityEdible As Double";
 //BA.debugLineNum = 653;BA.debugLine="Return LastProbabilityEdible";
if (true) return _lastprobabilityedible;
 //BA.debugLineNum = 655;BA.debugLine="End Sub";
return 0;
}
public static double  _getprobabilitypoisonous(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 658;BA.debugLine="Public Sub GetProbabilityPoisonous As Double";
 //BA.debugLineNum = 660;BA.debugLine="Return LastProbabilityPoisonous";
if (true) return _lastprobabilitypoisonous;
 //BA.debugLineNum = 662;BA.debugLine="End Sub";
return 0;
}
public static String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 56;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 58;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 60;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 62;BA.debugLine="LastProbabilityEdible = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 63;BA.debugLine="LastProbabilityPoisonous = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 65;BA.debugLine="End Sub";
return "";
}
public static boolean  _ismodelloaded(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 695;BA.debugLine="Public Sub IsModelLoaded As Boolean";
 //BA.debugLineNum = 697;BA.debugLine="Return IsLoaded";
if (true) return _isloaded;
 //BA.debugLineNum = 699;BA.debugLine="End Sub";
return false;
}
public static boolean  _loadmodel(anywheresoftware.b4a.BA _ba,String _filename) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.List _weightmatrix = null;
anywheresoftware.b4a.objects.collections.List _biasvector = null;
int _expectedinput = 0;
int _expectedoutput = 0;
int _j = 0;
anywheresoftware.b4a.objects.collections.List _weightrow = null;
 //BA.debugLineNum = 72;BA.debugLine="Public Sub LoadModel(FileName As String) As Boolea";
 //BA.debugLineNum = 74;BA.debugLine="Try";
try { //BA.debugLineNum = 76;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 78;BA.debugLine="Dim Parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 80;BA.debugLine="Parser.Initialize(File.ReadString(File.DirAssets";
_parser.Initialize(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename));
 //BA.debugLineNum = 82;BA.debugLine="Model = Parser.NextObject";
_model = _parser.NextObject();
 //BA.debugLineNum = 88;BA.debugLine="FeaturesInfo = Model.Get(\"features\")";
_featuresinfo = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("features"))));
 //BA.debugLineNum = 90;BA.debugLine="LayerSizes = Model.Get(\"layer_sizes\")";
_layersizes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("layer_sizes"))));
 //BA.debugLineNum = 92;BA.debugLine="Coefs = Model.Get(\"coefs\")";
_coefs = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("coefs"))));
 //BA.debugLineNum = 94;BA.debugLine="Intercepts = Model.Get(\"intercepts\")";
_intercepts = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("intercepts"))));
 //BA.debugLineNum = 96;BA.debugLine="Classes = Model.Get(\"classes\")";
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("classes"))));
 //BA.debugLineNum = 98;BA.debugLine="ScalerScale = Model.Get(\"scaler_scale\")";
_scalerscale = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("scaler_scale"))));
 //BA.debugLineNum = 100;BA.debugLine="NumOriginalFeatures = Model.Get(\"n_original_feat";
_numoriginalfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_original_features"))));
 //BA.debugLineNum = 102;BA.debugLine="NumEncodedFeatures = Model.Get(\"n_encoded_featur";
_numencodedfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_encoded_features"))));
 //BA.debugLineNum = 104;BA.debugLine="NumLayers = Model.Get(\"n_layers\")";
_numlayers = (int)(BA.ObjectToNumber(_model.Get((Object)("n_layers"))));
 //BA.debugLineNum = 106;BA.debugLine="HiddenActivation = Model.Get(\"activation\")";
_hiddenactivation = BA.ObjectToString(_model.Get((Object)("activation")));
 //BA.debugLineNum = 108;BA.debugLine="OutputActivation = Model.Get(\"output_activation\"";
_outputactivation = BA.ObjectToString(_model.Get((Object)("output_activation")));
 //BA.debugLineNum = 114;BA.debugLine="If Model.Get(\"model_type\") <> \"ANN\" Then";
if ((_model.Get((Object)("model_type"))).equals((Object)("ANN")) == false) { 
 //BA.debugLineNum = 116;BA.debugLine="Log(\"ERROR: Invalid model type.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063276","ERROR: Invalid model type.",0);
 //BA.debugLineNum = 118;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 122;BA.debugLine="If FeaturesInfo.Size <> NumOriginalFeatures Then";
if (_featuresinfo.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 124;BA.debugLine="Log(\"ERROR: Incorrect number of original featur";
anywheresoftware.b4a.keywords.Common.LogImpl("84063284","ERROR: Incorrect number of original features.",0);
 //BA.debugLineNum = 126;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 130;BA.debugLine="If NumOriginalFeatures <> 22 Then";
if (_numoriginalfeatures!=22) { 
 //BA.debugLineNum = 132;BA.debugLine="Log(\"ERROR: Expected 22 original features.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063292","ERROR: Expected 22 original features.",0);
 //BA.debugLineNum = 134;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 138;BA.debugLine="If ScalerScale.Size <> NumEncodedFeatures Then";
if (_scalerscale.getSize()!=_numencodedfeatures) { 
 //BA.debugLineNum = 140;BA.debugLine="Log(\"ERROR: Scaler dimension mismatch.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063300","ERROR: Scaler dimension mismatch.",0);
 //BA.debugLineNum = 142;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 146;BA.debugLine="If LayerSizes.Size <> NumLayers Then";
if (_layersizes.getSize()!=_numlayers) { 
 //BA.debugLineNum = 148;BA.debugLine="Log(\"ERROR: Invalid layer dimensions.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063308","ERROR: Invalid layer dimensions.",0);
 //BA.debugLineNum = 150;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 154;BA.debugLine="If Coefs.Size <> NumLayers - 1 Then";
if (_coefs.getSize()!=_numlayers-1) { 
 //BA.debugLineNum = 156;BA.debugLine="Log(\"ERROR: Invalid number of weight matrices.\"";
anywheresoftware.b4a.keywords.Common.LogImpl("84063316","ERROR: Invalid number of weight matrices.",0);
 //BA.debugLineNum = 158;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 162;BA.debugLine="If Intercepts.Size <> NumLayers - 1 Then";
if (_intercepts.getSize()!=_numlayers-1) { 
 //BA.debugLineNum = 164;BA.debugLine="Log(\"ERROR: Invalid number of bias vectors.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063324","ERROR: Invalid number of bias vectors.",0);
 //BA.debugLineNum = 166;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 170;BA.debugLine="If Classes.Size <> 2 Then";
if (_classes.getSize()!=2) { 
 //BA.debugLineNum = 172;BA.debugLine="Log(\"ERROR: Binary classification is required.\"";
anywheresoftware.b4a.keywords.Common.LogImpl("84063332","ERROR: Binary classification is required.",0);
 //BA.debugLineNum = 174;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 178;BA.debugLine="If Classes.Get(0) <> 0 Or Classes.Get(1) <> 1 Th";
if ((_classes.Get((int) (0))).equals((Object)(0)) == false || (_classes.Get((int) (1))).equals((Object)(1)) == false) { 
 //BA.debugLineNum = 180;BA.debugLine="Log(\"ERROR: Expected classes [0, 1].\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063340","ERROR: Expected classes [0, 1].",0);
 //BA.debugLineNum = 182;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 186;BA.debugLine="If OutputActivation <> \"logistic\" Then";
if ((_outputactivation).equals("logistic") == false) { 
 //BA.debugLineNum = 188;BA.debugLine="Log(\"ERROR: Unsupported output activation.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063348","ERROR: Unsupported output activation.",0);
 //BA.debugLineNum = 190;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 194;BA.debugLine="If HiddenActivation <> \"relu\" And _            H";
if ((_hiddenactivation).equals("relu") == false && (_hiddenactivation).equals("tanh") == false && (_hiddenactivation).equals("logistic") == false && (_hiddenactivation).equals("identity") == false) { 
 //BA.debugLineNum = 199;BA.debugLine="Log(\"ERROR: Unsupported hidden activation: \" &";
anywheresoftware.b4a.keywords.Common.LogImpl("84063359","ERROR: Unsupported hidden activation: "+_hiddenactivation,0);
 //BA.debugLineNum = 201;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 205;BA.debugLine="If LayerSizes.Get(0) <> NumEncodedFeatures Then";
if ((_layersizes.Get((int) (0))).equals((Object)(_numencodedfeatures)) == false) { 
 //BA.debugLineNum = 207;BA.debugLine="Log(\"ERROR: ANN input layer dimension mismatch.";
anywheresoftware.b4a.keywords.Common.LogImpl("84063367","ERROR: ANN input layer dimension mismatch.",0);
 //BA.debugLineNum = 209;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 213;BA.debugLine="If LayerSizes.Get(NumLayers - 1) <> 1 Then";
if ((_layersizes.Get((int) (_numlayers-1))).equals((Object)(1)) == false) { 
 //BA.debugLineNum = 215;BA.debugLine="Log(\"ERROR: Expected one output neuron for bina";
anywheresoftware.b4a.keywords.Common.LogImpl("84063375","ERROR: Expected one output neuron for binary classification.",0);
 //BA.debugLineNum = 217;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 225;BA.debugLine="For i = 0 To NumLayers - 2";
{
final int step69 = 1;
final int limit69 = (int) (_numlayers-2);
_i = (int) (0) ;
for (;_i <= limit69 ;_i = _i + step69 ) {
 //BA.debugLineNum = 227;BA.debugLine="Dim WeightMatrix As List = Coefs.Get(i)";
_weightmatrix = new anywheresoftware.b4a.objects.collections.List();
_weightmatrix = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_coefs.Get(_i)));
 //BA.debugLineNum = 229;BA.debugLine="Dim BiasVector As List = Intercepts.Get(i)";
_biasvector = new anywheresoftware.b4a.objects.collections.List();
_biasvector = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_intercepts.Get(_i)));
 //BA.debugLineNum = 231;BA.debugLine="Dim ExpectedInput As Int = LayerSizes.Get(i)";
_expectedinput = (int)(BA.ObjectToNumber(_layersizes.Get(_i)));
 //BA.debugLineNum = 233;BA.debugLine="Dim ExpectedOutput As Int = LayerSizes.Get(i +";
_expectedoutput = (int)(BA.ObjectToNumber(_layersizes.Get((int) (_i+1))));
 //BA.debugLineNum = 235;BA.debugLine="If WeightMatrix.Size <> ExpectedInput Then";
if (_weightmatrix.getSize()!=_expectedinput) { 
 //BA.debugLineNum = 237;BA.debugLine="Log(\"ERROR: Weight matrix row mismatch at laye";
anywheresoftware.b4a.keywords.Common.LogImpl("84063397","ERROR: Weight matrix row mismatch at layer "+BA.NumberToString(_i),0);
 //BA.debugLineNum = 239;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 243;BA.debugLine="If BiasVector.Size <> ExpectedOutput Then";
if (_biasvector.getSize()!=_expectedoutput) { 
 //BA.debugLineNum = 245;BA.debugLine="Log(\"ERROR: Bias vector size mismatch at layer";
anywheresoftware.b4a.keywords.Common.LogImpl("84063405","ERROR: Bias vector size mismatch at layer "+BA.NumberToString(_i),0);
 //BA.debugLineNum = 247;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 251;BA.debugLine="For j = 0 To WeightMatrix.Size - 1";
{
final int step82 = 1;
final int limit82 = (int) (_weightmatrix.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit82 ;_j = _j + step82 ) {
 //BA.debugLineNum = 253;BA.debugLine="Dim WeightRow As List = WeightMatrix.Get(j)";
_weightrow = new anywheresoftware.b4a.objects.collections.List();
_weightrow = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_weightmatrix.Get(_j)));
 //BA.debugLineNum = 255;BA.debugLine="If WeightRow.Size <> ExpectedOutput Then";
if (_weightrow.getSize()!=_expectedoutput) { 
 //BA.debugLineNum = 257;BA.debugLine="Log(\"ERROR: Weight matrix column mismatch at";
anywheresoftware.b4a.keywords.Common.LogImpl("84063417","ERROR: Weight matrix column mismatch at layer "+BA.NumberToString(_i),0);
 //BA.debugLineNum = 259;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 }
};
 }
};
 //BA.debugLineNum = 271;BA.debugLine="IsLoaded = True";
_isloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 273;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063433","====================================",0);
 //BA.debugLineNum = 275;BA.debugLine="Log(\"ANN model loaded successfully.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063435","ANN model loaded successfully.",0);
 //BA.debugLineNum = 277;BA.debugLine="Log(\"Original features: \" & NumOriginalFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("84063437","Original features: "+BA.NumberToString(_numoriginalfeatures),0);
 //BA.debugLineNum = 279;BA.debugLine="Log(\"Encoded features: \" & NumEncodedFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("84063439","Encoded features: "+BA.NumberToString(_numencodedfeatures),0);
 //BA.debugLineNum = 281;BA.debugLine="Log(\"Number of layers: \" & NumLayers)";
anywheresoftware.b4a.keywords.Common.LogImpl("84063441","Number of layers: "+BA.NumberToString(_numlayers),0);
 //BA.debugLineNum = 283;BA.debugLine="Log(\"Hidden activation: \" & HiddenActivation)";
anywheresoftware.b4a.keywords.Common.LogImpl("84063443","Hidden activation: "+_hiddenactivation,0);
 //BA.debugLineNum = 285;BA.debugLine="Log(\"Output activation: \" & OutputActivation)";
anywheresoftware.b4a.keywords.Common.LogImpl("84063445","Output activation: "+_outputactivation,0);
 //BA.debugLineNum = 287;BA.debugLine="Log(\"ANN architecture:\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063447","ANN architecture:",0);
 //BA.debugLineNum = 289;BA.debugLine="For i = 0 To LayerSizes.Size - 1";
{
final int step99 = 1;
final int limit99 = (int) (_layersizes.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit99 ;_i = _i + step99 ) {
 //BA.debugLineNum = 291;BA.debugLine="Log(\"Layer \" & i & \": \" & LayerSizes.Get(i) & \"";
anywheresoftware.b4a.keywords.Common.LogImpl("84063451","Layer "+BA.NumberToString(_i)+": "+BA.ObjectToString(_layersizes.Get(_i))+" neurons",0);
 }
};
 //BA.debugLineNum = 295;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84063455","====================================",0);
 //BA.debugLineNum = 297;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e105) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e105); //BA.debugLineNum = 301;BA.debugLine="Log(\"ERROR loading ANN model: \" & LastException.";
anywheresoftware.b4a.keywords.Common.LogImpl("84063461","ERROR loading ANN model: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 303;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 305;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 309;BA.debugLine="End Sub";
return false;
}
public static int  _predict(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _encoded = null;
 //BA.debugLineNum = 552;BA.debugLine="Public Sub Predict(InputValues As List) As Int";
 //BA.debugLineNum = 554;BA.debugLine="If IsLoaded = False Then";
if (_isloaded==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 556;BA.debugLine="Log(\"ERROR: ANN model is not loaded.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390916","ERROR: ANN model is not loaded.",0);
 //BA.debugLineNum = 558;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 562;BA.debugLine="Try";
try { //BA.debugLineNum = 564;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 566;BA.debugLine="LastProbabilityEdible = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 568;BA.debugLine="LastProbabilityPoisonous = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 574;BA.debugLine="Dim Encoded() As Double = EncodeInput(InputValue";
_encoded = _encodeinput(_ba,_inputvalues);
 //BA.debugLineNum = 576;BA.debugLine="If Encoded = Null Then";
if (_encoded== null) { 
 //BA.debugLineNum = 578;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 586;BA.debugLine="LastProbabilityPoisonous = ForwardPropagation(En";
_lastprobabilitypoisonous = _forwardpropagation(_ba,_encoded);
 //BA.debugLineNum = 588;BA.debugLine="LastProbabilityEdible = 1 - LastProbabilityPoiso";
_lastprobabilityedible = 1-_lastprobabilitypoisonous;
 //BA.debugLineNum = 594;BA.debugLine="If LastProbabilityPoisonous >= 0.5 Then";
if (_lastprobabilitypoisonous>=0.5) { 
 //BA.debugLineNum = 596;BA.debugLine="LastPrediction = 1";
_lastprediction = (int) (1);
 }else {
 //BA.debugLineNum = 600;BA.debugLine="LastPrediction = 0";
_lastprediction = (int) (0);
 };
 //BA.debugLineNum = 608;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390968","====================================",0);
 //BA.debugLineNum = 610;BA.debugLine="Log(\"ANN Prediction Results\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390970","ANN Prediction Results",0);
 //BA.debugLineNum = 612;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390972","====================================",0);
 //BA.debugLineNum = 614;BA.debugLine="Log(\"Predicted class: \" & LastPrediction)";
anywheresoftware.b4a.keywords.Common.LogImpl("84390974","Predicted class: "+BA.NumberToString(_lastprediction),0);
 //BA.debugLineNum = 616;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 618;BA.debugLine="Log(\"Predicted label: Edible\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390978","Predicted label: Edible",0);
 }else {
 //BA.debugLineNum = 622;BA.debugLine="Log(\"Predicted label: Poisonous\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390982","Predicted label: Poisonous",0);
 };
 //BA.debugLineNum = 626;BA.debugLine="Log(\"Probability Edible: \" & LastProbabilityEdib";
anywheresoftware.b4a.keywords.Common.LogImpl("84390986","Probability Edible: "+BA.NumberToString(_lastprobabilityedible),0);
 //BA.debugLineNum = 628;BA.debugLine="Log(\"Probability Poisonous: \" & LastProbabilityP";
anywheresoftware.b4a.keywords.Common.LogImpl("84390988","Probability Poisonous: "+BA.NumberToString(_lastprobabilitypoisonous),0);
 //BA.debugLineNum = 630;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("84390990","====================================",0);
 //BA.debugLineNum = 632;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 } 
       catch (Exception e34) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e34); //BA.debugLineNum = 636;BA.debugLine="Log(\"ANN prediction error: \" & LastException.Mes";
anywheresoftware.b4a.keywords.Common.LogImpl("84390996","ANN prediction error: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 638;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 640;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 644;BA.debugLine="End Sub";
return 0;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 23;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 25;BA.debugLine="Private Model As Map";
_model = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 27;BA.debugLine="Private FeaturesInfo As List";
_featuresinfo = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 28;BA.debugLine="Private LayerSizes As List";
_layersizes = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 29;BA.debugLine="Private Coefs As List";
_coefs = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 30;BA.debugLine="Private Intercepts As List";
_intercepts = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 31;BA.debugLine="Private Classes As List";
_classes = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 33;BA.debugLine="Private ScalerScale As List";
_scalerscale = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 35;BA.debugLine="Private NumOriginalFeatures As Int";
_numoriginalfeatures = 0;
 //BA.debugLineNum = 36;BA.debugLine="Private NumEncodedFeatures As Int";
_numencodedfeatures = 0;
 //BA.debugLineNum = 37;BA.debugLine="Private NumLayers As Int";
_numlayers = 0;
 //BA.debugLineNum = 39;BA.debugLine="Private HiddenActivation As String";
_hiddenactivation = "";
 //BA.debugLineNum = 40;BA.debugLine="Private OutputActivation As String";
_outputactivation = "";
 //BA.debugLineNum = 42;BA.debugLine="Private IsLoaded As Boolean = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 44;BA.debugLine="Private LastPrediction As Int = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 46;BA.debugLine="Private LastProbabilityEdible As Double = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 47;BA.debugLine="Private LastProbabilityPoisonous As Double = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public static double  _sigmoid(anywheresoftware.b4a.BA _ba,double _x) throws Exception{
double _e = 0;
 //BA.debugLineNum = 409;BA.debugLine="Private Sub Sigmoid(X As Double) As Double";
 //BA.debugLineNum = 411;BA.debugLine="If X >= 0 Then";
if (_x>=0) { 
 //BA.debugLineNum = 413;BA.debugLine="Dim E As Double = Power(2.718281828459045, -X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,-_x);
 //BA.debugLineNum = 415;BA.debugLine="Return 1 / (1 + E)";
if (true) return 1/(double)(1+_e);
 }else {
 //BA.debugLineNum = 419;BA.debugLine="Dim E As Double = Power(2.718281828459045, X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,_x);
 //BA.debugLineNum = 421;BA.debugLine="Return E / (1 + E)";
if (true) return _e/(double)(1+_e);
 };
 //BA.debugLineNum = 425;BA.debugLine="End Sub";
return 0;
}
}
