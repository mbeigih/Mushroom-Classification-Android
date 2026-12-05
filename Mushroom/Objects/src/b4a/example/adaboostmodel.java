package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class adaboostmodel {
private static adaboostmodel mostCurrent = new adaboostmodel();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.collections.Map _model = null;
public static anywheresoftware.b4a.objects.collections.List _featuresinfo = null;
public static anywheresoftware.b4a.objects.collections.List _trees = null;
public static anywheresoftware.b4a.objects.collections.List _classes = null;
public static anywheresoftware.b4a.objects.collections.List _estimatorweights = null;
public static int _numoriginalfeatures = 0;
public static int _numencodedfeatures = 0;
public static int _numestimators = 0;
public static boolean _isloaded = false;
public static int _lastprediction = 0;
public static double _lastprobabilityedible = 0;
public static double _lastprobabilitypoisonous = 0;
public static double _lastediblescore = 0;
public static double _lastpoisonousscore = 0;
public static double _lastdecision = 0;
public b4a.example.main _main = null;
public b4a.example.rfmodel _rfmodel = null;
public b4a.example.svmmodel _svmmodel = null;
public b4a.example.xgboostmodel _xgboostmodel = null;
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
 //BA.debugLineNum = 152;BA.debugLine="Private Sub EncodeInput(InputValues As List) As Do";
 //BA.debugLineNum = 154;BA.debugLine="If InputValues.Size <> NumOriginalFeatures Then";
if (_inputvalues.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 156;BA.debugLine="Log(\"ERROR: Input must contain exactly \" & NumOr";
anywheresoftware.b4a.keywords.Common.LogImpl("81900548","ERROR: Input must contain exactly "+BA.NumberToString(_numoriginalfeatures)+" values.",0);
 //BA.debugLineNum = 158;BA.debugLine="Return Null";
if (true) return (double[])(anywheresoftware.b4a.keywords.Common.Null);
 };
 //BA.debugLineNum = 162;BA.debugLine="Dim Encoded(NumEncodedFeatures) As Double";
_encoded = new double[_numencodedfeatures];
;
 //BA.debugLineNum = 168;BA.debugLine="For i = 0 To FeaturesInfo.Size - 1";
{
final int step6 = 1;
final int limit6 = (int) (_featuresinfo.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit6 ;_i = _i + step6 ) {
 //BA.debugLineNum = 170;BA.debugLine="Dim Feature As Map = FeaturesInfo.Get(i)";
_feature = new anywheresoftware.b4a.objects.collections.Map();
_feature = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_featuresinfo.Get(_i)));
 //BA.debugLineNum = 172;BA.debugLine="Dim FeatureName As String = Feature.Get(\"name\")";
_featurename = BA.ObjectToString(_feature.Get((Object)("name")));
 //BA.debugLineNum = 174;BA.debugLine="Dim FillValue As String = Feature.Get(\"fill_valu";
_fillvalue = BA.ObjectToString(_feature.Get((Object)("fill_value")));
 //BA.debugLineNum = 176;BA.debugLine="Dim Categories As List = Feature.Get(\"categories";
_categories = new anywheresoftware.b4a.objects.collections.List();
_categories = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_feature.Get((Object)("categories"))));
 //BA.debugLineNum = 178;BA.debugLine="Dim Offset As Int = Feature.Get(\"offset\")";
_offset = (int)(BA.ObjectToNumber(_feature.Get((Object)("offset"))));
 //BA.debugLineNum = 180;BA.debugLine="Dim InputValue As String = InputValues.Get(i)";
_inputvalue = BA.ObjectToString(_inputvalues.Get(_i));
 //BA.debugLineNum = 186;BA.debugLine="If InputValue = \"?\" Or InputValue = \"\" Then";
if ((_inputvalue).equals("?") || (_inputvalue).equals("")) { 
 //BA.debugLineNum = 188;BA.debugLine="InputValue = FillValue";
_inputvalue = _fillvalue;
 };
 //BA.debugLineNum = 196;BA.debugLine="For j = 0 To Categories.Size - 1";
{
final int step16 = 1;
final int limit16 = (int) (_categories.getSize()-1);
_j = (int) (0) ;
for (;_j <= limit16 ;_j = _j + step16 ) {
 //BA.debugLineNum = 198;BA.debugLine="Dim Category As String = Categories.Get(j)";
_category = BA.ObjectToString(_categories.Get(_j));
 //BA.debugLineNum = 200;BA.debugLine="If InputValue = Category Then";
if ((_inputvalue).equals(_category)) { 
 //BA.debugLineNum = 202;BA.debugLine="If Offset + j >= 0 And Offset + j < NumEncoded";
if (_offset+_j>=0 && _offset+_j<_numencodedfeatures) { 
 //BA.debugLineNum = 204;BA.debugLine="Encoded(Offset + j) = 1";
_encoded[(int) (_offset+_j)] = 1;
 };
 //BA.debugLineNum = 208;BA.debugLine="Exit";
if (true) break;
 };
 }
};
 }
};
 //BA.debugLineNum = 216;BA.debugLine="Return Encoded";
if (true) return _encoded;
 //BA.debugLineNum = 218;BA.debugLine="End Sub";
return null;
}
public static double  _getdecisionfunction(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 556;BA.debugLine="Public Sub GetDecisionFunction As Double";
 //BA.debugLineNum = 558;BA.debugLine="Return LastDecision";
if (true) return _lastdecision;
 //BA.debugLineNum = 560;BA.debugLine="End Sub";
return 0;
}
public static double  _getediblescore(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 542;BA.debugLine="Public Sub GetEdibleScore As Double";
 //BA.debugLineNum = 544;BA.debugLine="Return LastEdibleScore";
if (true) return _lastediblescore;
 //BA.debugLineNum = 546;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberofencodedfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 614;BA.debugLine="Public Sub GetNumberOfEncodedFeatures As Int";
 //BA.debugLineNum = 616;BA.debugLine="Return NumEncodedFeatures";
if (true) return _numencodedfeatures;
 //BA.debugLineNum = 618;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoforiginalfeatures(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 607;BA.debugLine="Public Sub GetNumberOfOriginalFeatures As Int";
 //BA.debugLineNum = 609;BA.debugLine="Return NumOriginalFeatures";
if (true) return _numoriginalfeatures;
 //BA.debugLineNum = 611;BA.debugLine="End Sub";
return 0;
}
public static int  _getnumberoftrees(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 600;BA.debugLine="Public Sub GetNumberOfTrees As Int";
 //BA.debugLineNum = 602;BA.debugLine="Return NumEstimators";
if (true) return _numestimators;
 //BA.debugLineNum = 604;BA.debugLine="End Sub";
return 0;
}
public static double  _getpoisonousscore(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 549;BA.debugLine="Public Sub GetPoisonousScore As Double";
 //BA.debugLineNum = 551;BA.debugLine="Return LastPoisonousScore";
if (true) return _lastpoisonousscore;
 //BA.debugLineNum = 553;BA.debugLine="End Sub";
return 0;
}
public static int  _getpredictedclass(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 563;BA.debugLine="Public Sub GetPredictedClass As Int";
 //BA.debugLineNum = 565;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 //BA.debugLineNum = 567;BA.debugLine="End Sub";
return 0;
}
public static String  _getpredictedlabel(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 570;BA.debugLine="Public Sub GetPredictedLabel As String";
 //BA.debugLineNum = 572;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 574;BA.debugLine="Return \"Edible\"";
if (true) return "Edible";
 }else if(_lastprediction==1) { 
 //BA.debugLineNum = 578;BA.debugLine="Return \"Poisonous\"";
if (true) return "Poisonous";
 }else {
 //BA.debugLineNum = 582;BA.debugLine="Return \"Unknown\"";
if (true) return "Unknown";
 };
 //BA.debugLineNum = 586;BA.debugLine="End Sub";
return "";
}
public static double  _getprobabilityedible(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 528;BA.debugLine="Public Sub GetProbabilityEdible As Double";
 //BA.debugLineNum = 530;BA.debugLine="Return LastProbabilityEdible";
if (true) return _lastprobabilityedible;
 //BA.debugLineNum = 532;BA.debugLine="End Sub";
return 0;
}
public static double  _getprobabilitypoisonous(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 535;BA.debugLine="Public Sub GetProbabilityPoisonous As Double";
 //BA.debugLineNum = 537;BA.debugLine="Return LastProbabilityPoisonous";
if (true) return _lastprobabilitypoisonous;
 //BA.debugLineNum = 539;BA.debugLine="End Sub";
return 0;
}
public static String  _initialize(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 54;BA.debugLine="Public Sub Initialize";
 //BA.debugLineNum = 56;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 58;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 60;BA.debugLine="LastProbabilityEdible = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 61;BA.debugLine="LastProbabilityPoisonous = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 63;BA.debugLine="LastEdibleScore = 0";
_lastediblescore = 0;
 //BA.debugLineNum = 64;BA.debugLine="LastPoisonousScore = 0";
_lastpoisonousscore = 0;
 //BA.debugLineNum = 66;BA.debugLine="LastDecision = 0";
_lastdecision = 0;
 //BA.debugLineNum = 68;BA.debugLine="End Sub";
return "";
}
public static boolean  _ismodelloaded(anywheresoftware.b4a.BA _ba) throws Exception{
 //BA.debugLineNum = 593;BA.debugLine="Public Sub IsModelLoaded As Boolean";
 //BA.debugLineNum = 595;BA.debugLine="Return IsLoaded";
if (true) return _isloaded;
 //BA.debugLineNum = 597;BA.debugLine="End Sub";
return false;
}
public static boolean  _loadmodel(anywheresoftware.b4a.BA _ba,String _filename) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
int _declaredestimators = 0;
 //BA.debugLineNum = 72;BA.debugLine="Public Sub LoadModel(FileName As String) As Boolea";
 //BA.debugLineNum = 74;BA.debugLine="Try";
try { //BA.debugLineNum = 76;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 78;BA.debugLine="Dim Parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 79;BA.debugLine="Parser.Initialize(File.ReadString(File.DirAssets";
_parser.Initialize(anywheresoftware.b4a.keywords.Common.File.ReadString(anywheresoftware.b4a.keywords.Common.File.getDirAssets(),_filename));
 //BA.debugLineNum = 81;BA.debugLine="Model = Parser.NextObject";
_model = _parser.NextObject();
 //BA.debugLineNum = 83;BA.debugLine="FeaturesInfo = Model.Get(\"features\")";
_featuresinfo = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("features"))));
 //BA.debugLineNum = 84;BA.debugLine="Trees = Model.Get(\"trees\")";
_trees = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("trees"))));
 //BA.debugLineNum = 85;BA.debugLine="Classes = Model.Get(\"classes\")";
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("classes"))));
 //BA.debugLineNum = 86;BA.debugLine="EstimatorWeights = Model.Get(\"estimator_weights\"";
_estimatorweights = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_model.Get((Object)("estimator_weights"))));
 //BA.debugLineNum = 88;BA.debugLine="NumOriginalFeatures = Model.Get(\"n_original_feat";
_numoriginalfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_original_features"))));
 //BA.debugLineNum = 89;BA.debugLine="NumEncodedFeatures = Model.Get(\"n_encoded_featur";
_numencodedfeatures = (int)(BA.ObjectToNumber(_model.Get((Object)("n_encoded_features"))));
 //BA.debugLineNum = 91;BA.debugLine="Dim DeclaredEstimators As Int = Model.Get(\"n_est";
_declaredestimators = (int)(BA.ObjectToNumber(_model.Get((Object)("n_estimators"))));
 //BA.debugLineNum = 94;BA.debugLine="NumEstimators = Trees.Size";
_numestimators = _trees.getSize();
 //BA.debugLineNum = 96;BA.debugLine="Log(\"------------------------------------\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835032","------------------------------------",0);
 //BA.debugLineNum = 97;BA.debugLine="Log(\"AdaBoost JSON diagnostics\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835033","AdaBoost JSON diagnostics",0);
 //BA.debugLineNum = 98;BA.debugLine="Log(\"Declared estimators: \" & DeclaredEstimators";
anywheresoftware.b4a.keywords.Common.LogImpl("81835034","Declared estimators: "+BA.NumberToString(_declaredestimators),0);
 //BA.debugLineNum = 99;BA.debugLine="Log(\"Actual trees: \" & Trees.Size)";
anywheresoftware.b4a.keywords.Common.LogImpl("81835035","Actual trees: "+BA.NumberToString(_trees.getSize()),0);
 //BA.debugLineNum = 100;BA.debugLine="Log(\"Estimator weights: \" & EstimatorWeights.Siz";
anywheresoftware.b4a.keywords.Common.LogImpl("81835036","Estimator weights: "+BA.NumberToString(_estimatorweights.getSize()),0);
 //BA.debugLineNum = 101;BA.debugLine="Log(\"------------------------------------\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835037","------------------------------------",0);
 //BA.debugLineNum = 103;BA.debugLine="If FeaturesInfo.Size <> NumOriginalFeatures Then";
if (_featuresinfo.getSize()!=_numoriginalfeatures) { 
 //BA.debugLineNum = 104;BA.debugLine="Log(\"ERROR: Number of original features is inco";
anywheresoftware.b4a.keywords.Common.LogImpl("81835040","ERROR: Number of original features is incorrect.",0);
 //BA.debugLineNum = 105;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 108;BA.debugLine="If Classes.Size <> 2 Then";
if (_classes.getSize()!=2) { 
 //BA.debugLineNum = 109;BA.debugLine="Log(\"ERROR: Binary classification is required.\"";
anywheresoftware.b4a.keywords.Common.LogImpl("81835045","ERROR: Binary classification is required.",0);
 //BA.debugLineNum = 110;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 113;BA.debugLine="If EstimatorWeights.Size < Trees.Size Then";
if (_estimatorweights.getSize()<_trees.getSize()) { 
 //BA.debugLineNum = 114;BA.debugLine="Log(\"ERROR: There are fewer weights than export";
anywheresoftware.b4a.keywords.Common.LogImpl("81835050","ERROR: There are fewer weights than exported trees.",0);
 //BA.debugLineNum = 115;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 118;BA.debugLine="If NumOriginalFeatures <= 0 Or NumEncodedFeature";
if (_numoriginalfeatures<=0 || _numencodedfeatures<=0) { 
 //BA.debugLineNum = 119;BA.debugLine="Log(\"ERROR: Invalid feature dimensions.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835055","ERROR: Invalid feature dimensions.",0);
 //BA.debugLineNum = 120;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 123;BA.debugLine="If Trees.Size = 0 Then";
if (_trees.getSize()==0) { 
 //BA.debugLineNum = 124;BA.debugLine="Log(\"ERROR: No trees found in JSON.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835060","ERROR: No trees found in JSON.",0);
 //BA.debugLineNum = 125;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 128;BA.debugLine="IsLoaded = True";
_isloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 130;BA.debugLine="Log(\"AdaBoost model loaded successfully.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81835066","AdaBoost model loaded successfully.",0);
 //BA.debugLineNum = 131;BA.debugLine="Log(\"Number of active trees: \" & NumEstimators)";
anywheresoftware.b4a.keywords.Common.LogImpl("81835067","Number of active trees: "+BA.NumberToString(_numestimators),0);
 //BA.debugLineNum = 132;BA.debugLine="Log(\"Original features: \" & NumOriginalFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("81835068","Original features: "+BA.NumberToString(_numoriginalfeatures),0);
 //BA.debugLineNum = 133;BA.debugLine="Log(\"Encoded features: \" & NumEncodedFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("81835069","Encoded features: "+BA.NumberToString(_numencodedfeatures),0);
 //BA.debugLineNum = 135;BA.debugLine="Return True";
if (true) return anywheresoftware.b4a.keywords.Common.True;
 } 
       catch (Exception e47) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e47); //BA.debugLineNum = 139;BA.debugLine="Log(\"ERROR loading model: \" & LastException.Mess";
anywheresoftware.b4a.keywords.Common.LogImpl("81835075","ERROR loading model: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 140;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 141;BA.debugLine="Return False";
if (true) return anywheresoftware.b4a.keywords.Common.False;
 };
 //BA.debugLineNum = 145;BA.debugLine="End Sub";
return false;
}
public static int  _predict(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _encoded = null;
double[] _scores = null;
double _totalweight = 0;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _tree = null;
int _predictedclass = 0;
double _weight = 0;
 //BA.debugLineNum = 324;BA.debugLine="Public Sub Predict(InputValues As List) As Int";
 //BA.debugLineNum = 326;BA.debugLine="If IsLoaded = False Then";
if (_isloaded==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 328;BA.debugLine="Log(\"ERROR: AdaBoost model is not loaded.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031620","ERROR: AdaBoost model is not loaded.",0);
 //BA.debugLineNum = 330;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 334;BA.debugLine="Try";
try { //BA.debugLineNum = 340;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 342;BA.debugLine="LastProbabilityEdible = 0";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 344;BA.debugLine="LastProbabilityPoisonous = 0";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 346;BA.debugLine="LastEdibleScore = 0";
_lastediblescore = 0;
 //BA.debugLineNum = 348;BA.debugLine="LastPoisonousScore = 0";
_lastpoisonousscore = 0;
 //BA.debugLineNum = 350;BA.debugLine="LastDecision = 0";
_lastdecision = 0;
 //BA.debugLineNum = 356;BA.debugLine="Dim Encoded() As Double = EncodeInput(InputValue";
_encoded = _encodeinput(_ba,_inputvalues);
 //BA.debugLineNum = 358;BA.debugLine="If Encoded = Null Then";
if (_encoded== null) { 
 //BA.debugLineNum = 360;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 368;BA.debugLine="Dim Scores(2) As Double";
_scores = new double[(int) (2)];
;
 //BA.debugLineNum = 370;BA.debugLine="Dim TotalWeight As Double = 0";
_totalweight = 0;
 //BA.debugLineNum = 372;BA.debugLine="For i = 0 To Trees.Size - 1";
{
final int step18 = 1;
final int limit18 = (int) (_trees.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit18 ;_i = _i + step18 ) {
 //BA.debugLineNum = 374;BA.debugLine="Dim Tree As Map = Trees.Get(i)";
_tree = new anywheresoftware.b4a.objects.collections.Map();
_tree = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_trees.Get(_i)));
 //BA.debugLineNum = 376;BA.debugLine="Dim PredictedClass As Int";
_predictedclass = 0;
 //BA.debugLineNum = 378;BA.debugLine="PredictedClass = PredictTree(Tree, Encoded)";
_predictedclass = _predicttree(_ba,_tree,_encoded);
 //BA.debugLineNum = 380;BA.debugLine="If PredictedClass < 0 Or PredictedClass > 1 The";
if (_predictedclass<0 || _predictedclass>1) { 
 //BA.debugLineNum = 382;BA.debugLine="Log(\"ERROR: Tree prediction failed at tree \" &";
anywheresoftware.b4a.keywords.Common.LogImpl("82031674","ERROR: Tree prediction failed at tree "+BA.NumberToString(_i),0);
 //BA.debugLineNum = 384;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 388;BA.debugLine="Dim Weight As Double = EstimatorWeights.Get(i)";
_weight = (double)(BA.ObjectToNumber(_estimatorweights.Get(_i)));
 //BA.debugLineNum = 390;BA.debugLine="Scores(PredictedClass) = Scores(PredictedClass)";
_scores[_predictedclass] = _scores[_predictedclass]+_weight;
 //BA.debugLineNum = 392;BA.debugLine="TotalWeight = TotalWeight + Weight";
_totalweight = _totalweight+_weight;
 }
};
 //BA.debugLineNum = 400;BA.debugLine="If TotalWeight <= 0 Then";
if (_totalweight<=0) { 
 //BA.debugLineNum = 402;BA.debugLine="Log(\"ERROR: Invalid total estimator weight.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031694","ERROR: Invalid total estimator weight.",0);
 //BA.debugLineNum = 404;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 412;BA.debugLine="LastEdibleScore = Scores(0)";
_lastediblescore = _scores[(int) (0)];
 //BA.debugLineNum = 414;BA.debugLine="LastPoisonousScore = Scores(1)";
_lastpoisonousscore = _scores[(int) (1)];
 //BA.debugLineNum = 422;BA.debugLine="LastDecision = (Scores(1) - Scores(0)) / TotalWe";
_lastdecision = (_scores[(int) (1)]-_scores[(int) (0)])/(double)_totalweight;
 //BA.debugLineNum = 431;BA.debugLine="LastProbabilityPoisonous = Sigmoid(2 * LastDecis";
_lastprobabilitypoisonous = _sigmoid(_ba,2*_lastdecision);
 //BA.debugLineNum = 433;BA.debugLine="LastProbabilityEdible = 1 - LastProbabilityPoiso";
_lastprobabilityedible = 1-_lastprobabilitypoisonous;
 //BA.debugLineNum = 439;BA.debugLine="If Scores(1) > Scores(0) Then";
if (_scores[(int) (1)]>_scores[(int) (0)]) { 
 //BA.debugLineNum = 441;BA.debugLine="LastPrediction = 1";
_lastprediction = (int) (1);
 }else {
 //BA.debugLineNum = 445;BA.debugLine="LastPrediction = 0";
_lastprediction = (int) (0);
 };
 //BA.debugLineNum = 453;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031745","====================================",0);
 //BA.debugLineNum = 455;BA.debugLine="Log(\"AdaBoost Prediction Results\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031747","AdaBoost Prediction Results",0);
 //BA.debugLineNum = 457;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031749","====================================",0);
 //BA.debugLineNum = 459;BA.debugLine="Log(\"Predicted class: \" & LastPrediction)";
anywheresoftware.b4a.keywords.Common.LogImpl("82031751","Predicted class: "+BA.NumberToString(_lastprediction),0);
 //BA.debugLineNum = 461;BA.debugLine="If LastPrediction = 0 Then";
if (_lastprediction==0) { 
 //BA.debugLineNum = 463;BA.debugLine="Log(\"Predicted label: Edible\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031755","Predicted label: Edible",0);
 }else {
 //BA.debugLineNum = 467;BA.debugLine="Log(\"Predicted label: Poisonous\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031759","Predicted label: Poisonous",0);
 };
 //BA.debugLineNum = 471;BA.debugLine="Log(\"Edible weighted vote: \" & LastEdibleScore)";
anywheresoftware.b4a.keywords.Common.LogImpl("82031763","Edible weighted vote: "+BA.NumberToString(_lastediblescore),0);
 //BA.debugLineNum = 473;BA.debugLine="Log(\"Poisonous weighted vote: \" & LastPoisonousS";
anywheresoftware.b4a.keywords.Common.LogImpl("82031765","Poisonous weighted vote: "+BA.NumberToString(_lastpoisonousscore),0);
 //BA.debugLineNum = 475;BA.debugLine="Log(\"Total weight: \" & TotalWeight)";
anywheresoftware.b4a.keywords.Common.LogImpl("82031767","Total weight: "+BA.NumberToString(_totalweight),0);
 //BA.debugLineNum = 477;BA.debugLine="Log(\"Decision function: \" & LastDecision)";
anywheresoftware.b4a.keywords.Common.LogImpl("82031769","Decision function: "+BA.NumberToString(_lastdecision),0);
 //BA.debugLineNum = 479;BA.debugLine="Log(\"Probability Edible: \" & LastProbabilityEdib";
anywheresoftware.b4a.keywords.Common.LogImpl("82031771","Probability Edible: "+BA.NumberToString(_lastprobabilityedible),0);
 //BA.debugLineNum = 481;BA.debugLine="Log(\"Probability Poisonous: \" & LastProbabilityP";
anywheresoftware.b4a.keywords.Common.LogImpl("82031773","Probability Poisonous: "+BA.NumberToString(_lastprobabilitypoisonous),0);
 //BA.debugLineNum = 483;BA.debugLine="Log(\"====================================\")";
anywheresoftware.b4a.keywords.Common.LogImpl("82031775","====================================",0);
 //BA.debugLineNum = 485;BA.debugLine="Return LastPrediction";
if (true) return _lastprediction;
 } 
       catch (Exception e62) {
			(_ba.processBA == null ? _ba : _ba.processBA).setLastException(e62); //BA.debugLineNum = 489;BA.debugLine="Log(\"PREDICTION ERROR: \" & LastException.Message";
anywheresoftware.b4a.keywords.Common.LogImpl("82031781","PREDICTION ERROR: "+anywheresoftware.b4a.keywords.Common.LastException(_ba).getMessage(),0);
 //BA.debugLineNum = 491;BA.debugLine="LastPrediction = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 493;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 497;BA.debugLine="End Sub";
return 0;
}
public static int  _predicttree(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.Map _tree,double[] _encoded) throws Exception{
anywheresoftware.b4a.objects.collections.List _leftnodes = null;
anywheresoftware.b4a.objects.collections.List _rightnodes = null;
anywheresoftware.b4a.objects.collections.List _featurenodes = null;
anywheresoftware.b4a.objects.collections.List _thresholdnodes = null;
anywheresoftware.b4a.objects.collections.List _values = null;
int _node = 0;
int _featureindex = 0;
anywheresoftware.b4a.objects.collections.List _leafvalues = null;
double _class0value = 0;
double _class1value = 0;
double _threshold = 0;
double _featurevalue = 0;
 //BA.debugLineNum = 231;BA.debugLine="Private Sub PredictTree(Tree As Map, Encoded() As";
 //BA.debugLineNum = 233;BA.debugLine="Dim LeftNodes As List = Tree.Get(\"left\")";
_leftnodes = new anywheresoftware.b4a.objects.collections.List();
_leftnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("left"))));
 //BA.debugLineNum = 235;BA.debugLine="Dim RightNodes As List = Tree.Get(\"right\")";
_rightnodes = new anywheresoftware.b4a.objects.collections.List();
_rightnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("right"))));
 //BA.debugLineNum = 237;BA.debugLine="Dim FeatureNodes As List = Tree.Get(\"feature\")";
_featurenodes = new anywheresoftware.b4a.objects.collections.List();
_featurenodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("feature"))));
 //BA.debugLineNum = 239;BA.debugLine="Dim ThresholdNodes As List = Tree.Get(\"threshold\"";
_thresholdnodes = new anywheresoftware.b4a.objects.collections.List();
_thresholdnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("threshold"))));
 //BA.debugLineNum = 241;BA.debugLine="Dim Values As List = Tree.Get(\"values\")";
_values = new anywheresoftware.b4a.objects.collections.List();
_values = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("values"))));
 //BA.debugLineNum = 243;BA.debugLine="Dim Node As Int = 0";
_node = (int) (0);
 //BA.debugLineNum = 249;BA.debugLine="Do While Node >= 0 And Node < FeatureNodes.Size";
while (_node>=0 && _node<_featurenodes.getSize()) {
 //BA.debugLineNum = 251;BA.debugLine="Dim FeatureIndex As Int = FeatureNodes.Get(Node)";
_featureindex = (int)(BA.ObjectToNumber(_featurenodes.Get(_node)));
 //BA.debugLineNum = 257;BA.debugLine="If FeatureIndex < 0 Then";
if (_featureindex<0) { 
 //BA.debugLineNum = 259;BA.debugLine="Dim LeafValues As List = Values.Get(Node)";
_leafvalues = new anywheresoftware.b4a.objects.collections.List();
_leafvalues = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_values.Get(_node)));
 //BA.debugLineNum = 261;BA.debugLine="Dim Class0Value As Double = LeafValues.Get(0)";
_class0value = (double)(BA.ObjectToNumber(_leafvalues.Get((int) (0))));
 //BA.debugLineNum = 263;BA.debugLine="Dim Class1Value As Double = LeafValues.Get(1)";
_class1value = (double)(BA.ObjectToNumber(_leafvalues.Get((int) (1))));
 //BA.debugLineNum = 265;BA.debugLine="If Class1Value > Class0Value Then";
if (_class1value>_class0value) { 
 //BA.debugLineNum = 267;BA.debugLine="Return 1";
if (true) return (int) (1);
 }else {
 //BA.debugLineNum = 271;BA.debugLine="Return 0";
if (true) return (int) (0);
 };
 };
 //BA.debugLineNum = 281;BA.debugLine="If FeatureIndex >= Encoded.Length Then";
if (_featureindex>=_encoded.length) { 
 //BA.debugLineNum = 283;BA.debugLine="Log(\"ERROR: Invalid feature index.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81966132","ERROR: Invalid feature index.",0);
 //BA.debugLineNum = 285;BA.debugLine="Return -1";
if (true) return (int) (-1);
 };
 //BA.debugLineNum = 293;BA.debugLine="Dim Threshold As Double = ThresholdNodes.Get(Nod";
_threshold = (double)(BA.ObjectToNumber(_thresholdnodes.Get(_node)));
 //BA.debugLineNum = 295;BA.debugLine="Dim FeatureValue As Double = Encoded(FeatureInde";
_featurevalue = _encoded[_featureindex];
 //BA.debugLineNum = 301;BA.debugLine="If FeatureValue <= Threshold Then";
if (_featurevalue<=_threshold) { 
 //BA.debugLineNum = 303;BA.debugLine="Node = LeftNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_leftnodes.Get(_node)));
 }else {
 //BA.debugLineNum = 307;BA.debugLine="Node = RightNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_rightnodes.Get(_node)));
 };
 }
;
 //BA.debugLineNum = 313;BA.debugLine="Log(\"ERROR: Invalid tree traversal.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81966162","ERROR: Invalid tree traversal.",0);
 //BA.debugLineNum = 315;BA.debugLine="Return -1";
if (true) return (int) (-1);
 //BA.debugLineNum = 317;BA.debugLine="End Sub";
return 0;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 22;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 24;BA.debugLine="Private Model As Map";
_model = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 26;BA.debugLine="Private FeaturesInfo As List";
_featuresinfo = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 27;BA.debugLine="Private Trees As List";
_trees = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 28;BA.debugLine="Private Classes As List";
_classes = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 29;BA.debugLine="Private EstimatorWeights As List";
_estimatorweights = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 31;BA.debugLine="Private NumOriginalFeatures As Int";
_numoriginalfeatures = 0;
 //BA.debugLineNum = 32;BA.debugLine="Private NumEncodedFeatures As Int";
_numencodedfeatures = 0;
 //BA.debugLineNum = 33;BA.debugLine="Private NumEstimators As Int";
_numestimators = 0;
 //BA.debugLineNum = 35;BA.debugLine="Private IsLoaded As Boolean = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 37;BA.debugLine="Private LastPrediction As Int = -1";
_lastprediction = (int) (-1);
 //BA.debugLineNum = 39;BA.debugLine="Private LastProbabilityEdible As Double";
_lastprobabilityedible = 0;
 //BA.debugLineNum = 40;BA.debugLine="Private LastProbabilityPoisonous As Double";
_lastprobabilitypoisonous = 0;
 //BA.debugLineNum = 42;BA.debugLine="Private LastEdibleScore As Double";
_lastediblescore = 0;
 //BA.debugLineNum = 43;BA.debugLine="Private LastPoisonousScore As Double";
_lastpoisonousscore = 0;
 //BA.debugLineNum = 45;BA.debugLine="Private LastDecision As Double";
_lastdecision = 0;
 //BA.debugLineNum = 47;BA.debugLine="End Sub";
return "";
}
public static double  _sigmoid(anywheresoftware.b4a.BA _ba,double _x) throws Exception{
double _e = 0;
 //BA.debugLineNum = 505;BA.debugLine="Private Sub Sigmoid(X As Double) As Double";
 //BA.debugLineNum = 507;BA.debugLine="If X >= 0 Then";
if (_x>=0) { 
 //BA.debugLineNum = 509;BA.debugLine="Dim E As Double = Power(2.718281828459045, -X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,-_x);
 //BA.debugLineNum = 511;BA.debugLine="Return 1 / (1 + E)";
if (true) return 1/(double)(1+_e);
 }else {
 //BA.debugLineNum = 515;BA.debugLine="Dim E As Double = Power(2.718281828459045, X)";
_e = anywheresoftware.b4a.keywords.Common.Power(2.718281828459045,_x);
 //BA.debugLineNum = 517;BA.debugLine="Return E / (1 + E)";
if (true) return _e/(double)(1+_e);
 };
 //BA.debugLineNum = 521;BA.debugLine="End Sub";
return 0;
}
}
