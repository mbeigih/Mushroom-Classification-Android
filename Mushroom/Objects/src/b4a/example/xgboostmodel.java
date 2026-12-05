package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class xgboostmodel {
private static xgboostmodel mostCurrent = new xgboostmodel();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.collections.Map _model = null;
public static anywheresoftware.b4a.objects.collections.List _featuresinfo = null;
public static anywheresoftware.b4a.objects.collections.List _trees = null;
public static anywheresoftware.b4a.objects.collections.List _classes = null;
public static int _numoriginalfeatures = 0;
public static int _numencodedfeatures = 0;
public static int _numestimators = 0;
public static double _basemargin = 0;
public static boolean _zeroismissing = false;
public static boolean _isloaded = false;
public static int _lastprediction = 0;
public static double _lastprobabilityedible = 0;
public static double _lastprobabilitypoisonous = 0;
public static double _lastrawmargin = 0;
public b4a.example.main _main = null;
public b4a.example.rfmodel _rfmodel = null;
public b4a.example.svmmodel _svmmodel = null;
public b4a.example.adaboostmodel _adaboostmodel = null;
public b4a.example.annmodel _annmodel = null;
public static double[]  _encodeinput(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _encoded = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _feature = null;
String _featurename = "";
String _fillvalue = "";
anywheresoftware.b4a.objects.collections.List _categories = null;
int _offset = 0;
String _inputvalue = "";
int _j = 0;
String _category = "";
int _encodedindex = 0;
 //BA.debugLineNum = 195;BA.debugLine="Private Sub EncodeInput(InputValues As List) As Do";
 //BA.debugLineNum = 197;BA.debugLine="If InputValues.Size <> NumOriginalFeatures Then";
if (_inputvalues.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 199;BA.debugLine="Log(\"ERROR: Input must contain exactly \" & NumOr";
anywheresoftware.b4a.keywords.Common.LogImpl("83080196","ERROR: Input must contain exactly "+BA.NumberToString(_numoriginalfeatures)+" values.",0);
 //BA.debugLineNum = 201;BA.debugLine="Return Null";
if (true) return (double[])(anywheresoftware.b4a.keywords.Common.Null);
 };
 //BA.debugLineNum = 205;BA.debugLine="Dim Encoded(NumEncodedFeatures) As Double";
_encoded = new double[_numencodedfeatures];
;
 //BA.debugLineNum = 211;BA.debugLine="For i = 0 To FeaturesInfo.Size - 1";
{
final int step6 = 1;
final int limit6 = (int) (_featuresinfo.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 213;BA.debugLine="Dim Feature As Map = FeaturesInfo.Get(i)";
_feature = new anywheresoftware.b4a.objects.collections.Map();
_feature = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_featuresinfo.Get(_i)));
 //BA.debugLineNum = 215;BA.debugLine="Dim FeatureName As String = Feature.Get(\"name\")";
_featurename = BA.ObjectToString(_feature.Get((Object)("name")));
 //BA.debugLineNum = 217;BA.debugLine="Dim FillValue As String = Feature.Get(\"fill_valu";
_fillvalue = BA.ObjectToString(_feature.Get((Object)("fill_value")));
 //BA.debugLineNum = 219;BA.debugLine="Dim Categories As List = Feature.Get(\"categories";
_categories = new anywheresoftware.b4a.objects.collections.List();
_categories = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_feature.Get((Object)("categories"))));
 //BA.debugLineNum = 221;BA.debugLine="Dim Offset As Int = Feature.Get(\"offset\")";
_offset = (int)(BA.ObjectToNumber(_feature.Get((Object)("offset"))));
 //BA.debugLineNum = 223;BA.debugLine="Dim InputValue As String = InputValues.Get(i)";
_inputvalue = BA.ObjectToString(_inputvalues.Get(_i));
 //BA.debugLineNum = 229;BA.debugLine="If InputValue = \"?\" Or InputValue = \"\" Then";
if ((_inputvalue).equals("?") || (_inputvalue).equals("")) { 
 //BA.debugLineNum = 231;BA.debugLine="InputValue = FillValue";
_inputvalue = _fillvalue;
 };
 //BA.debugLineNum = 239;BA.debugLine="For j = 0 To Categories.Size - 1";
{
final int step16 = 1;
final int limit16 = (int) (_categories.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit16 ;_j = _j + step16 ) {
 //BA.debugLineNum = 241;BA.debugLine="Dim Category As String = Categories.Get(j)";
_category = BA.ObjectToString(_categories.Get(_j));
 //BA.debugLineNum = 243;BA.debugLine="If InputValue = Category Then";
if ((_inputvalue).equals(_category)) { 
 //BA.debugLineNum = 245;BA.debugLine="Dim EncodedIndex As Int = Offset + j";
_encodedindex = (int) (_offset+_j);
 //BA.debugLineNum = 247;BA.debugLine="If EncodedIndex >= 0 And EncodedIndex < NumEnc";
if (_encodedindex>=0 && _encodedindex<_numencodedfeatures) { 
 //BA.debugLineNum = 249;BA.debugLine="Encoded(EncodedIndex) = 1";
_encoded[_encodedindex] = 1;
 };
 //BA.debugLineNum = 253;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 }
};
 //BA.debugLineNum = 261;BA.debugLine="Return Encoded";
if (true) return _encoded;
 //BA.debugLineNum = 263;BA.debugLine="End Sub";
return null;
}
public static int  _getnumberofencodedfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 589;BA.debugLine="Public Sub GetNumberOfEncodedFeatures As Int";
 //BA.debugLineNum = 591;BA.debugLine="Return NumEncodedFeatures";
if (true) return _numencodedfeatures;
 //BA.debugLineNum = 593;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoforiginalfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 582;BA.debugLine="Public Sub GetNumberOfOriginalFeatures As Int";
 //BA.debugLineNum = 584;BA.debugLine="Return NumOriginalFeatures";
if (true) return _numoriginalfeatures;
 //BA.debugLineNum = 586;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoftrees(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 575;BA.debugLine="Public Sub GetNumberOfTrees As Int";
 //BA.debugLineNum = 577;BA.debugLine="Return NumEstimators";
if (true) return _numestimators;
 //BA.debugLineNum = 579;BA.debugLine="End Sub";
return 0;
}
public static int  _getpredictedclass(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 538;BA.debugLine="Public Sub GetPredictedClass As Int";
 //BA.debugLineNum = 540;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 //BA.debugLineNum = 542;BA.debugLine="End Sub";
return 0;
}
public static String  _getpredictedlabel(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 545;BA.debugLine="Public Sub GetPredictedLabel As String";
 //BA.debugLineNum = 547;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 549;BA.debugLine="Return \"Edible\"";
if (true) return "Edible";
 }else if(_lastprediction==1) { 
 //BA.debugLineNum = 553;BA.debugLine="Return \"Poisonous\"";
if (true) return "Poisonous";
 }else {
 //BA.debugLineNum = 557;BA.debugLine="Return \"Unknown\"";
if (true) return "Unknown";
 };
 //BA.debugLineNum = 561;BA.debugLine="End Sub";
return "";
}
public static double  _getprobabilityedible(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 517;BA.debugLine="Public Sub GetProbabilityEdible As Double";
 //BA.debugLineNum = 519;BA.debugLine="Return LastProbabilityEdible";
if (true) return _lastprobabilityedible;
 //BA.debugLineNum = 521;BA.debugLine="End Sub";
return 0;
}
public static double  _getprobabilitypoisonous(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 524;BA.debugLine="Public Sub GetProbabilityPoisonous As Double";
 //BA.debugLineNum = 526;BA.debugLine="Return LastProbabilityPoisonous";
if (true) return _lastprobabilitypoisonous;
 //BA.debugLineNum = 528;BA.debugLine="End Sub";
return 0;
}
public static double  _getrawmargin(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 531;BA.debugLine="Public Sub GetRawMargin As Double";
 //BA.debugLineNum = 533;BA.debugLine="Return LastRawMargin";
if (true) return _lastrawmargin;
 //BA.debugLineNum = 535;BA.debugLine="End Sub";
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
 //BA.debugLineNum = 65;BA.debugLine="LastRawMargin = 0";
_lastrawmargin = 0;
 //BA.debugLineNum = 67;BA.debugLine="End Sub";
return "";
}
public static boolean  _ismodelloaded(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 568;BA.debugLine="Public Sub IsModelLoaded As Boolean";
 //BA.debugLineNum = 570;BA.debugLine="Return IsLoaded";
if (true) return _isloaded;
 //BA.debugLineNum = 572;BA.debugLine="End Sub";
return false;
}
public static boolean  _loadmodel(anywheresoftware.b4a.BA _ba,String _filename) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
 //BA.debugLineNum = 74;BA.debugLine="Public Sub LoadModel(FileName As String) As Boolea";
 //BA.debugLineNum = 76;BA.debugLine="Try";
try { //BA.debugLineNum = 78;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 80;BA.debugLine="Dim Parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 82;BA.debugLine="Parser.Initialize(File.ReadString(File.DirAssets";
_parser.Initialize(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename));
 //BA.debugLineNum = 84;BA.debugLine="Model = Parser.NextObject";
_model = _parser.NextObject();
 //BA.debugLineNum = 90;BA.debugLine="FeaturesInfo = Model.Get(\"features\")";
_featuresinfo = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("features"))));
 //BA.debugLineNum = 92;BA.debugLine="Trees = Model.Get(\"trees\")";
_trees = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("trees"))));
 //BA.debugLineNum = 94;BA.debugLine="Classes = Model.Get(\"classes\")";
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("classes"))));
 //BA.debugLineNum = 96;BA.debugLine="NumOriginalFeatures = Model.Get(\"n_original_feat";
_numoriginalfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_original_features"))));
 //BA.debugLineNum = 98;BA.debugLine="NumEncodedFeatures = Model.Get(\"n_encoded_featur";
_numencodedfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_encoded_features"))));
 //BA.debugLineNum = 100;BA.debugLine="NumEstimators = Model.Get(\"n_estimators\")";
_numestimators = (int)(BA.ObjectToNumber(_model.Get((Object)("n_estimators"))));
 //BA.debugLineNum = 102;BA.debugLine="BaseMargin = Model.Get(\"base_margin\")";
_basemargin = (double)(BA.ObjectToNumber(_model.Get((Object)("base_margin"))));
 //BA.debugLineNum = 104;BA.debugLine="ZeroIsMissing = Model.Get(\"zero_is_missing\")";
_zeroismissing = BA.ObjectToBoolean(_model.Get((Object)("zero_is_missing")));
 //BA.debugLineNum = 110;BA.debugLine="If Model.Get(\"objective\") <> \"binary:logistic\" T";
if ((_model.Get((Object)("objective"))).equals((Object)("binary:logistic")) == false) { 
 //BA.debugLineNum = 112;BA.debugLine="Log(\"ERROR: Unsupported XGBoost objective.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014694","ERROR: Unsupported XGBoost objective.",0);
 //BA.debugLineNum = 114;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 118;BA.debugLine="If FeaturesInfo.Size <> NumOriginalFeatures Then";
if (_featuresinfo.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 120;BA.debugLine="Log(\"ERROR: Incorrect number of original featur";
anywheresoftware.b4a.keywords.Common.LogImpl("83014702","ERROR: Incorrect number of original features.",0);
 //BA.debugLineNum = 122;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 126;BA.debugLine="If Classes.Size <> 2 Then";
if (_classes.getSize()!=2) { 
 //BA.debugLineNum = 128;BA.debugLine="Log(\"ERROR: Binary classification is required.\"";
anywheresoftware.b4a.keywords.Common.LogImpl("83014710","ERROR: Binary classification is required.",0);
 //BA.debugLineNum = 130;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 134;BA.debugLine="If Trees.Size <> NumEstimators Then";
if (_trees.getSize()!=_numestimators) { 
 //BA.debugLineNum = 136;BA.debugLine="Log(\"ERROR: Number of trees is incorrect.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014718","ERROR: Number of trees is incorrect.",0);
 //BA.debugLineNum = 138;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 142;BA.debugLine="If NumOriginalFeatures <> 22 Then";
if (_numoriginalfeatures!=22) { 
 //BA.debugLineNum = 144;BA.debugLine="Log(\"ERROR: Expected 22 original features.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014726","ERROR: Expected 22 original features.",0);
 //BA.debugLineNum = 146;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 150;BA.debugLine="If NumEncodedFeatures <= 0 Or NumEstimators <= 0";
if (_numencodedfeatures<=0 || _numestimators<=0) { 
 //BA.debugLineNum = 152;BA.debugLine="Log(\"ERROR: Invalid model dimensions.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014734","ERROR: Invalid model dimensions.",0);
 //BA.debugLineNum = 154;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 158;BA.debugLine="IsLoaded = True";
_isloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 160;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014742","====================================",0);
 //BA.debugLineNum = 162;BA.debugLine="Log(\"XGBoost model loaded successfully.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014744","XGBoost model loaded successfully.",0);
 //BA.debugLineNum = 164;BA.debugLine="Log(\"Number of trees: \" & NumEstimators)";
anywheresoftware.b4a.keywords.Common.LogImpl("83014746","Number of trees: "+BA.NumberToString(_numestimators),0);
 //BA.debugLineNum = 166;BA.debugLine="Log(\"Original features: \" & NumOriginalFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("83014748","Original features: "+BA.NumberToString(_numoriginalfeatures),0);
 //BA.debugLineNum = 168;BA.debugLine="Log(\"Encoded features: \" & NumEncodedFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("83014750","Encoded features: "+BA.NumberToString(_numencodedfeatures),0);
 //BA.debugLineNum = 170;BA.debugLine="Log(\"Base margin: \" & BaseMargin)";
anywheresoftware.b4a.keywords.Common.LogImpl("83014752","Base margin: "+BA.NumberToString(_basemargin),0);
 //BA.debugLineNum = 172;BA.debugLine="Log(\"Zero is missing: \" & ZeroIsMissing)";
anywheresoftware.b4a.keywords.Common.LogImpl("83014754","Zero is missing: "+BA.ObjectToString(_zeroismissing),0);
 //BA.debugLineNum = 174;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83014756","====================================",0);
 //BA.debugLineNum = 176;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e49) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e49); //BA.debugLineNum = 180;BA.debugLine="Log(\"ERROR loading XGBoost model: \" & LastExcept";
anywheresoftware.b4a.keywords.Common.LogImpl("83014762","ERROR loading XGBoost model: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 182;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 184;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 188;BA.debugLine="End Sub";
return false;
}
public static int  _predict(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _encoded = null;
double _margin = 0;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _tree = null;
double _treeoutput = 0;
 //BA.debugLineNum = 388;BA.debugLine="Public Sub Predict(InputValues As List) As Int";
 //BA.debugLineNum = 390;BA.debugLine="If IsLoaded = False Then";
if (_isloaded==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 392;BA.debugLine="Log(\"ERROR: XGBoost model is not loaded.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276804","ERROR: XGBoost model is not loaded.",0);
 //BA.debugLineNum = 394;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 398;BA.debugLine="Try";
try { //BA.debugLineNum = 400;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 402;BA.debugLine="LastProbabilityEdible = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 404;BA.debugLine="LastProbabilityPoisonous = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 406;BA.debugLine="LastRawMargin = 0";
_lastrawmargin = 0;
 //BA.debugLineNum = 412;BA.debugLine="Dim Encoded() As Double = EncodeInput(InputValue";
_encoded = _encodeinput(_ba,_inputvalues);
 //BA.debugLineNum = 414;BA.debugLine="If Encoded = Null Then";
if (_encoded== null) { 
 //BA.debugLineNum = 416;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 424;BA.debugLine="Dim Margin As Double = BaseMargin";
_margin = _basemargin;
 //BA.debugLineNum = 430;BA.debugLine="For i = 0 To Trees.Size - 1";
{
final int step15 = 1;
final int limit15 = (int) (_trees.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit15 ;_i = _i + step15 ) {
 //BA.debugLineNum = 432;BA.debugLine="Dim Tree As Map = Trees.Get(i)";
_tree = new anywheresoftware.b4a.objects.collections.Map();
_tree = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_trees.Get(_i)));
 //BA.debugLineNum = 434;BA.debugLine="Dim TreeOutput As Double";
_treeoutput = 0;
 //BA.debugLineNum = 436;BA.debugLine="TreeOutput = PredictTree(Tree, Encoded)";
_treeoutput = _predicttree(_ba,_tree,_encoded);
 //BA.debugLineNum = 438;BA.debugLine="Margin = Margin + TreeOutput";
_margin = _margin+_treeoutput;
 }
};
 //BA.debugLineNum = 442;BA.debugLine="LastRawMargin = Margin";
_lastrawmargin = _margin;
 //BA.debugLineNum = 450;BA.debugLine="LastProbabilityPoisonous = Sigmoid(Margin)";
_lastprobabilitypoisonous = _sigmoid(_ba,_margin);
 //BA.debugLineNum = 452;BA.debugLine="LastProbabilityEdible = 1 - LastProbabilityPoiso";
_lastprobabilityedible = 1-_lastprobabilitypoisonous;
 //BA.debugLineNum = 458;BA.debugLine="If LastProbabilityPoisonous > 0.5 Then";
if (_lastprobabilitypoisonous>0.5) { 
 //BA.debugLineNum = 460;BA.debugLine="LastPrediction = 1";
_lastprediction = (int) (1);
 }else {
 //BA.debugLineNum = 464;BA.debugLine="LastPrediction = 0";
_lastprediction = (int) (0);
 };
 //BA.debugLineNum = 472;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276884","====================================",0);
 //BA.debugLineNum = 474;BA.debugLine="Log(\"XGBoost Prediction Results\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276886","XGBoost Prediction Results",0);
 //BA.debugLineNum = 476;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276888","====================================",0);
 //BA.debugLineNum = 478;BA.debugLine="Log(\"Predicted class: \" & LastPrediction)";
anywheresoftware.b4a.keywords.Common.LogImpl("83276890","Predicted class: "+BA.NumberToString(_lastprediction),0);
 //BA.debugLineNum = 480;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 482;BA.debugLine="Log(\"Predicted label: Edible\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276894","Predicted label: Edible",0);
 }else {
 //BA.debugLineNum = 486;BA.debugLine="Log(\"Predicted label: Poisonous\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276898","Predicted label: Poisonous",0);
 };
 //BA.debugLineNum = 490;BA.debugLine="Log(\"Raw margin: \" & LastRawMargin)";
anywheresoftware.b4a.keywords.Common.LogImpl("83276902","Raw margin: "+BA.NumberToString(_lastrawmargin),0);
 //BA.debugLineNum = 492;BA.debugLine="Log(\"Probability Edible: \" & LastProbabilityEdib";
anywheresoftware.b4a.keywords.Common.LogImpl("83276904","Probability Edible: "+BA.NumberToString(_lastprobabilityedible),0);
 //BA.debugLineNum = 494;BA.debugLine="Log(\"Probability Poisonous: \" & LastProbabilityP";
anywheresoftware.b4a.keywords.Common.LogImpl("83276906","Probability Poisonous: "+BA.NumberToString(_lastprobabilitypoisonous),0);
 //BA.debugLineNum = 496;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83276908","====================================",0);
 //BA.debugLineNum = 498;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 } 
       catch (Exception e44) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e44); //BA.debugLineNum = 502;BA.debugLine="Log(\"XGBoost prediction error: \" & LastException";
anywheresoftware.b4a.keywords.Common.LogImpl("83276914","XGBoost prediction error: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 504;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 506;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 510;BA.debugLine="End Sub";
return 0;
}
public static double  _predicttree(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.Map _tree,double[] _encoded) throws Exception{
anywheresoftware.b4a.objects.collections.List _leftnodes = null;
anywheresoftware.b4a.objects.collections.List _rightnodes = null;
anywheresoftware.b4a.objects.collections.List _missingnodes = null;
anywheresoftware.b4a.objects.collections.List _featurenodes = null;
anywheresoftware.b4a.objects.collections.List _thresholdnodes = null;
anywheresoftware.b4a.objects.collections.List _leafvalues = null;
int _node = 0;
int _featureindex = 0;
double _featurevalue = 0;
double _threshold = 0;
 //BA.debugLineNum = 279;BA.debugLine="Private Sub PredictTree(Tree As Map, Encoded() As";
 //BA.debugLineNum = 281;BA.debugLine="Dim LeftNodes As List = Tree.Get(\"left\")";
_leftnodes = new anywheresoftware.b4a.objects.collections.List();
_leftnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("left"))));
 //BA.debugLineNum = 283;BA.debugLine="Dim RightNodes As List = Tree.Get(\"right\")";
_rightnodes = new anywheresoftware.b4a.objects.collections.List();
_rightnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("right"))));
 //BA.debugLineNum = 285;BA.debugLine="Dim MissingNodes As List = Tree.Get(\"missing\")";
_missingnodes = new anywheresoftware.b4a.objects.collections.List();
_missingnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("missing"))));
 //BA.debugLineNum = 287;BA.debugLine="Dim FeatureNodes As List = Tree.Get(\"feature\")";
_featurenodes = new anywheresoftware.b4a.objects.collections.List();
_featurenodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("feature"))));
 //BA.debugLineNum = 289;BA.debugLine="Dim ThresholdNodes As List = Tree.Get(\"threshold\"";
_thresholdnodes = new anywheresoftware.b4a.objects.collections.List();
_thresholdnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("threshold"))));
 //BA.debugLineNum = 291;BA.debugLine="Dim LeafValues As List = Tree.Get(\"leaf\")";
_leafvalues = new anywheresoftware.b4a.objects.collections.List();
_leafvalues = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("leaf"))));
 //BA.debugLineNum = 293;BA.debugLine="Dim Node As Int = 0";
_node = (int) (0);
 //BA.debugLineNum = 295;BA.debugLine="Do While Node >= 0 And Node < FeatureNodes.Size";
while (_node>=0 && _node<_featurenodes.getSize()) {
 //BA.debugLineNum = 297;BA.debugLine="Dim FeatureIndex As Int = FeatureNodes.Get(Node)";
_featureindex = (int)(BA.ObjectToNumber(_featurenodes.Get(_node)));
 //BA.debugLineNum = 303;BA.debugLine="If FeatureIndex < 0 Then";
if (_featureindex<0) { 
 //BA.debugLineNum = 305;BA.debugLine="Return LeafValues.Get(Node)";
if (true) return (double)(BA.ObjectToNumber(_leafvalues.Get(_node)));
 };
 //BA.debugLineNum = 313;BA.debugLine="If FeatureIndex >= Encoded.Length Then";
if (_featureindex>=_encoded.length) { 
 //BA.debugLineNum = 315;BA.debugLine="Log(\"ERROR: Invalid feature index in XGBoost tr";
anywheresoftware.b4a.keywords.Common.LogImpl("83145764","ERROR: Invalid feature index in XGBoost tree.",0);
 //BA.debugLineNum = 317;BA.debugLine="Return 0";
if (true) return 0;
 };
 //BA.debugLineNum = 325;BA.debugLine="Dim FeatureValue As Double = Encoded(FeatureInde";
_featurevalue = _encoded[_featureindex];
 //BA.debugLineNum = 327;BA.debugLine="Dim Threshold As Double = ThresholdNodes.Get(Nod";
_threshold = (double)(BA.ObjectToNumber(_thresholdnodes.Get(_node)));
 //BA.debugLineNum = 334;BA.debugLine="If ZeroIsMissing And FeatureValue = 0 Then";
if (_zeroismissing && _featurevalue==0) { 
 //BA.debugLineNum = 336;BA.debugLine="Node = MissingNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_missingnodes.Get(_node)));
 }else {
 //BA.debugLineNum = 340;BA.debugLine="If FeatureValue < Threshold Then";
if (_featurevalue<_threshold) { 
 //BA.debugLineNum = 342;BA.debugLine="Node = LeftNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_leftnodes.Get(_node)));
 }else {
 //BA.debugLineNum = 346;BA.debugLine="Node = RightNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_rightnodes.Get(_node)));
 };
 };
 }
;
 //BA.debugLineNum = 354;BA.debugLine="Log(\"ERROR: Invalid XGBoost tree traversal.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("83145803","ERROR: Invalid XGBoost tree traversal.",0);
 //BA.debugLineNum = 356;BA.debugLine="Return 0";
if (true) return 0;
 //BA.debugLineNum = 358;BA.debugLine="End Sub";
return 0;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 25;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 27;BA.debugLine="Private Model As Map";
_model = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 29;BA.debugLine="Private FeaturesInfo As List";
_featuresinfo = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 30;BA.debugLine="Private Trees As List";
_trees = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 31;BA.debugLine="Private Classes As List";
_classes = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 33;BA.debugLine="Private NumOriginalFeatures As Int";
_numoriginalfeatures = 0;
 //BA.debugLineNum = 34;BA.debugLine="Private NumEncodedFeatures As Int";
_numencodedfeatures = 0;
 //BA.debugLineNum = 35;BA.debugLine="Private NumEstimators As Int";
_numestimators = 0;
 //BA.debugLineNum = 37;BA.debugLine="Private BaseMargin As Double";
_basemargin = 0;
 //BA.debugLineNum = 38;BA.debugLine="Private ZeroIsMissing As Boolean";
_zeroismissing = false;
 //BA.debugLineNum = 40;BA.debugLine="Private IsLoaded As Boolean = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 42;BA.debugLine="Private LastPrediction As Int = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 44;BA.debugLine="Private LastProbabilityEdible As Double = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 45;BA.debugLine="Private LastProbabilityPoisonous As Double = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 47;BA.debugLine="Private LastRawMargin As Double = 0";
_lastrawmargin = 0;
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public static double  _sigmoid(anywheresoftware.b4a.BA _ba,double _x) throws Exception{
double _e = 0;
 //BA.debugLineNum = 365;BA.debugLine="Private Sub Sigmoid(X As Double) As Double";
 //BA.debugLineNum = 367;BA.debugLine="If X >= 0 Then";
if (_x>=0) { 
 //BA.debugLineNum = 369;BA.debugLine="Dim E As Double = Power(2.718281828459045, -X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,-_x);
 //BA.debugLineNum = 371;BA.debugLine="Return 1 / (1 + E)";
if (true) return 1/(double)(1+_e);
 }else {
 //BA.debugLineNum = 375;BA.debugLine="Dim E As Double = Power(2.718281828459045, X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,_x);
 //BA.debugLineNum = 377;BA.debugLine="Return E / (1 + E)";
if (true) return _e/(double)(1+_e);
 };
 //BA.debugLineNum = 381;BA.debugLine="End Sub";
return 0;
}
}
