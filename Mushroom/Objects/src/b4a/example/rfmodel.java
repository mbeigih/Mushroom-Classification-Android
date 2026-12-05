package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class rfmodel {
private static rfmodel mostCurrent = new rfmodel();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.collections.Map _rfmodel = null;
public static anywheresoftware.b4a.objects.collections.List _rffeatures = null;
public static anywheresoftware.b4a.objects.collections.List _rftrees = null;
public static int _numclasses = 0;
public static int _numencodedfeatures = 0;
public static boolean _isloaded = false;
public b4a.example.main _main = null;
public b4a.example.svmmodel _svmmodel = null;
public b4a.example.adaboostmodel _adaboostmodel = null;
public b4a.example.xgboostmodel _xgboostmodel = null;
public b4a.example.annmodel _annmodel = null;
public static double[]  _encodeinput(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _x = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _info = null;
anywheresoftware.b4a.objects.collections.List _categories = null;
int _offset = 0;
String _inputvalue = "";
int _categoryindex = 0;
 //BA.debugLineNum = 58;BA.debugLine="Private Sub EncodeInput(InputValues As List) As Do";
 //BA.debugLineNum = 60;BA.debugLine="Dim X(NumEncodedFeatures) As Double";
_x = new double[_numencodedfeatures];
;
 //BA.debugLineNum = 62;BA.debugLine="For i = 0 To RFFeatures.Size - 1";
{
final int step2 = 1;
final int limit2 = (int) (_rffeatures.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 64;BA.debugLine="Dim Info As Map = RFFeatures.Get(i)";
_info = new anywheresoftware.b4a.objects.collections.Map();
_info = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_rffeatures.Get(_i)));
 //BA.debugLineNum = 66;BA.debugLine="Dim Categories As List = Info.Get(\"categories\")";
_categories = new anywheresoftware.b4a.objects.collections.List();
_categories = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_info.Get((Object)("categories"))));
 //BA.debugLineNum = 68;BA.debugLine="Dim Offset As Int = Info.Get(\"offset\")";
_offset = (int)(BA.ObjectToNumber(_info.Get((Object)("offset"))));
 //BA.debugLineNum = 70;BA.debugLine="Dim InputValue As String = InputValues.Get(i)";
_inputvalue = BA.ObjectToString(_inputvalues.Get(_i));
 //BA.debugLineNum = 73;BA.debugLine="If InputValue = \"\" Or InputValue = \"?\" Then";
if ((_inputvalue).equals("") || (_inputvalue).equals("?")) { 
 //BA.debugLineNum = 74;BA.debugLine="InputValue = Info.Get(\"fill_value\")";
_inputvalue = BA.ObjectToString(_info.Get((Object)("fill_value")));
 };
 //BA.debugLineNum = 78;BA.debugLine="Dim CategoryIndex As Int = Categories.IndexOf(In";
_categoryindex = _categories.IndexOf((Object)(_inputvalue));
 //BA.debugLineNum = 81;BA.debugLine="If CategoryIndex >= 0 Then";
if (_categoryindex>=0) { 
 //BA.debugLineNum = 83;BA.debugLine="X(Offset + CategoryIndex) = 1";
_x[(int) (_offset+_categoryindex)] = 1;
 };
 }
};
 //BA.debugLineNum = 89;BA.debugLine="Return X";
if (true) return _x;
 //BA.debugLineNum = 91;BA.debugLine="End Sub";
return null;
}
public static String  _loadmodel(anywheresoftware.b4a.BA _ba,String _filedir,String _filename) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
anywheresoftware.b4a.objects.collections.List _classes = null;
 //BA.debugLineNum = 24;BA.debugLine="Public Sub LoadModel(FileDir As String, FileName A";
 //BA.debugLineNum = 26;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 28;BA.debugLine="Dim Parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 30;BA.debugLine="Parser.Initialize(File.ReadString(FileDir, FileNa";
_parser.Initialize(anywheresoftware.b4a.keywords.Common.File.ReadString(_filedir,_filename));
 //BA.debugLineNum = 32;BA.debugLine="RFModel = Parser.NextObject";
_rfmodel = _parser.NextObject();
 //BA.debugLineNum = 34;BA.debugLine="RFFeatures = RFModel.Get(\"features\")";
_rffeatures = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_rfmodel.Get((Object)("features"))));
 //BA.debugLineNum = 35;BA.debugLine="RFTrees = RFModel.Get(\"trees\")";
_rftrees = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_rfmodel.Get((Object)("trees"))));
 //BA.debugLineNum = 37;BA.debugLine="Dim Classes As List = RFModel.Get(\"classes\")";
_classes = new anywheresoftware.b4a.objects.collections.List();
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_rfmodel.Get((Object)("classes"))));
 //BA.debugLineNum = 39;BA.debugLine="NumClasses = Classes.Size";
_numclasses = _classes.getSize();
 //BA.debugLineNum = 41;BA.debugLine="NumEncodedFeatures = RFModel.Get(\"n_encoded_featu";
_numencodedfeatures = (int)(BA.ObjectToNumber(_rfmodel.Get((Object)("n_encoded_features"))));
 //BA.debugLineNum = 43;BA.debugLine="IsLoaded = True";
_isloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 45;BA.debugLine="Log(\"Random Forest model loaded.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8983061","Random Forest model loaded.",0);
 //BA.debugLineNum = 46;BA.debugLine="Log(\"Number of trees: \" & RFTrees.Size)";
anywheresoftware.b4a.keywords.Common.LogImpl("8983062","Number of trees: "+BA.NumberToString(_rftrees.getSize()),0);
 //BA.debugLineNum = 47;BA.debugLine="Log(\"Encoded features: \" & NumEncodedFeatures)";
anywheresoftware.b4a.keywords.Common.LogImpl("8983063","Encoded features: "+BA.NumberToString(_numencodedfeatures),0);
 //BA.debugLineNum = 49;BA.debugLine="End Sub";
return "";
}
public static String  _predict(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _x = null;
double[] _totalprobabilities = null;
int _t = 0;
anywheresoftware.b4a.objects.collections.Map _tree = null;
double[] _treeprobabilities = null;
int _c = 0;
int _bestclass = 0;
anywheresoftware.b4a.objects.collections.List _classes = null;
int _predictedclass = 0;
String _classname = "";
String _result = "";
 //BA.debugLineNum = 148;BA.debugLine="Public Sub Predict(InputValues As List) As String";
 //BA.debugLineNum = 150;BA.debugLine="If IsLoaded = False Then";
if (_isloaded==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 152;BA.debugLine="Return \"ERROR: Model not loaded\"";
if (true) return "ERROR: Model not loaded";
 };
 //BA.debugLineNum = 156;BA.debugLine="If InputValues.Size <> RFFeatures.Size Then";
if (_inputvalues.getSize()!=_rffeatures.getSize()) { 
 //BA.debugLineNum = 158;BA.debugLine="Return \"ERROR: Expected \" & RFFeatures.Size & \"";
if (true) return "ERROR: Expected "+BA.NumberToString(_rffeatures.getSize())+" features";
 };
 //BA.debugLineNum = 163;BA.debugLine="Dim X() As Double = EncodeInput(InputValues)";
_x = _encodeinput(_ba,_inputvalues);
 //BA.debugLineNum = 166;BA.debugLine="Dim TotalProbabilities(NumClasses) As Double";
_totalprobabilities = new double[_numclasses];
;
 //BA.debugLineNum = 168;BA.debugLine="For t = 0 To RFTrees.Size - 1";
{
final int step9 = 1;
final int limit9 = (int) (_rftrees.getSize()-1);
_t = (int) (0) ;
for (;_t <= limit9 ;_t = _t + step9 ) {
 //BA.debugLineNum = 170;BA.debugLine="Dim Tree As Map = RFTrees.Get(t)";
_tree = new anywheresoftware.b4a.objects.collections.Map();
_tree = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_rftrees.Get(_t)));
 //BA.debugLineNum = 172;BA.debugLine="Dim TreeProbabilities() As Double = PredictTree(";
_treeprobabilities = _predicttree(_ba,_tree,_x);
 //BA.debugLineNum = 174;BA.debugLine="For c = 0 To NumClasses - 1";
{
final int step12 = 1;
final int limit12 = (int) (_numclasses-1);
_c = (int) (0) ;
for (;_c <= limit12 ;_c = _c + step12 ) {
 //BA.debugLineNum = 176;BA.debugLine="TotalProbabilities(c) = _                 Total";
_totalprobabilities[_c] = _totalprobabilities[_c]+_treeprobabilities[_c];
 }
};
 }
};
 //BA.debugLineNum = 184;BA.debugLine="For c = 0 To NumClasses - 1";
{
final int step16 = 1;
final int limit16 = (int) (_numclasses-1);
_c = (int) (0) ;
for (;_c <= limit16 ;_c = _c + step16 ) {
 //BA.debugLineNum = 186;BA.debugLine="TotalProbabilities(c) = _             TotalProba";
_totalprobabilities[_c] = _totalprobabilities[_c]/(double)_rftrees.getSize();
 }
};
 //BA.debugLineNum = 192;BA.debugLine="Dim BestClass As Int = 0";
_bestclass = (int) (0);
 //BA.debugLineNum = 194;BA.debugLine="For c = 1 To NumClasses - 1";
{
final int step20 = 1;
final int limit20 = (int) (_numclasses-1);
_c = (int) (1) ;
for (;_c <= limit20 ;_c = _c + step20 ) {
 //BA.debugLineNum = 196;BA.debugLine="If TotalProbabilities(c) > TotalProbabilities(Be";
if (_totalprobabilities[_c]>_totalprobabilities[_bestclass]) { 
 //BA.debugLineNum = 198;BA.debugLine="BestClass = c";
_bestclass = _c;
 };
 }
};
 //BA.debugLineNum = 204;BA.debugLine="Dim Classes As List = RFModel.Get(\"classes\")";
_classes = new anywheresoftware.b4a.objects.collections.List();
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_rfmodel.Get((Object)("classes"))));
 //BA.debugLineNum = 206;BA.debugLine="Dim PredictedClass As Int = Classes.Get(BestClass";
_predictedclass = (int)(BA.ObjectToNumber(_classes.Get(_bestclass)));
 //BA.debugLineNum = 208;BA.debugLine="Dim ClassName As String";
_classname = "";
 //BA.debugLineNum = 210;BA.debugLine="If PredictedClass = 0 Then";
if (_predictedclass==0) { 
 //BA.debugLineNum = 212;BA.debugLine="ClassName = \"Edible\"";
_classname = "Edible";
 }else {
 //BA.debugLineNum = 216;BA.debugLine="ClassName = \"Poisonous\"";
_classname = "Poisonous";
 };
 //BA.debugLineNum = 220;BA.debugLine="Dim Result As String";
_result = "";
 //BA.debugLineNum = 222;BA.debugLine="Result = \"Predicted class: \" & ClassName & CRLF";
_result = "Predicted class: "+_classname+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 224;BA.debugLine="Result = Result & \"Class code: \" & PredictedClass";
_result = _result+"Class code: "+BA.NumberToString(_predictedclass)+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 226;BA.debugLine="Result = Result & \"P(Edible): \" & _         Numbe";
_result = _result+"P(Edible): "+anywheresoftware.b4a.keywords.Common.NumberFormat(_totalprobabilities[(int) (0)],(int) (1),(int) (6))+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 229;BA.debugLine="Result = Result & \"P(Poisonous): \" & _         Nu";
_result = _result+"P(Poisonous): "+anywheresoftware.b4a.keywords.Common.NumberFormat(_totalprobabilities[(int) (1)],(int) (1),(int) (6));
 //BA.debugLineNum = 232;BA.debugLine="Log(Result)";
anywheresoftware.b4a.keywords.Common.LogImpl("81179732",_result,0);
 //BA.debugLineNum = 234;BA.debugLine="Return Result";
if (true) return _result;
 //BA.debugLineNum = 236;BA.debugLine="End Sub";
return "";
}
public static double[]  _predicttree(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.Map _tree,double[] _x) throws Exception{
anywheresoftware.b4a.objects.collections.List _leftnodes = null;
anywheresoftware.b4a.objects.collections.List _rightnodes = null;
anywheresoftware.b4a.objects.collections.List _features = null;
anywheresoftware.b4a.objects.collections.List _thresholds = null;
anywheresoftware.b4a.objects.collections.List _probabilities = null;
int _node = 0;
int _featureindex = 0;
double _threshold = 0;
anywheresoftware.b4a.objects.collections.List _leafprobabilities = null;
double[] _result = null;
int _i = 0;
 //BA.debugLineNum = 97;BA.debugLine="Private Sub PredictTree(Tree As Map, X() As Double";
 //BA.debugLineNum = 99;BA.debugLine="Dim LeftNodes As List = Tree.Get(\"left\")";
_leftnodes = new anywheresoftware.b4a.objects.collections.List();
_leftnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("left"))));
 //BA.debugLineNum = 100;BA.debugLine="Dim RightNodes As List = Tree.Get(\"right\")";
_rightnodes = new anywheresoftware.b4a.objects.collections.List();
_rightnodes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("right"))));
 //BA.debugLineNum = 101;BA.debugLine="Dim Features As List = Tree.Get(\"feature\")";
_features = new anywheresoftware.b4a.objects.collections.List();
_features = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("feature"))));
 //BA.debugLineNum = 102;BA.debugLine="Dim Thresholds As List = Tree.Get(\"threshold\")";
_thresholds = new anywheresoftware.b4a.objects.collections.List();
_thresholds = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("threshold"))));
 //BA.debugLineNum = 103;BA.debugLine="Dim Probabilities As List = Tree.Get(\"probabiliti";
_probabilities = new anywheresoftware.b4a.objects.collections.List();
_probabilities = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_tree.Get((Object)("probabilities"))));
 //BA.debugLineNum = 105;BA.debugLine="Dim Node As Int = 0";
_node = (int) (0);
 //BA.debugLineNum = 108;BA.debugLine="Do While True";
while (anywheresoftware.b4a.keywords.Common.True) {
 //BA.debugLineNum = 110;BA.debugLine="Dim FeatureIndex As Int = Features.Get(Node)";
_featureindex = (int)(BA.ObjectToNumber(_features.Get(_node)));
 //BA.debugLineNum = 113;BA.debugLine="If FeatureIndex < 0 Then Exit";
if (_featureindex<0) { 
if (true) break;};
 //BA.debugLineNum = 115;BA.debugLine="Dim Threshold As Double = Thresholds.Get(Node)";
_threshold = (double)(BA.ObjectToNumber(_thresholds.Get(_node)));
 //BA.debugLineNum = 117;BA.debugLine="If X(FeatureIndex) <= Threshold Then";
if (_x[_featureindex]<=_threshold) { 
 //BA.debugLineNum = 119;BA.debugLine="Node = LeftNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_leftnodes.Get(_node)));
 }else {
 //BA.debugLineNum = 123;BA.debugLine="Node = RightNodes.Get(Node)";
_node = (int)(BA.ObjectToNumber(_rightnodes.Get(_node)));
 };
 }
;
 //BA.debugLineNum = 130;BA.debugLine="Dim LeafProbabilities As List = Probabilities.Get";
_leafprobabilities = new anywheresoftware.b4a.objects.collections.List();
_leafprobabilities = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_probabilities.Get(_node)));
 //BA.debugLineNum = 132;BA.debugLine="Dim Result(NumClasses) As Double";
_result = new double[_numclasses];
;
 //BA.debugLineNum = 134;BA.debugLine="For i = 0 To NumClasses - 1";
{
final int step19 = 1;
final int limit19 = (int) (_numclasses-1);
_i = (int) (0) ;
for (;_i <= limit19 ;_i = _i + step19 ) {
 //BA.debugLineNum = 136;BA.debugLine="Result(i) = LeafProbabilities.Get(i)";
_result[_i] = (double)(BA.ObjectToNumber(_leafprobabilities.Get(_i)));
 }
};
 //BA.debugLineNum = 140;BA.debugLine="Return Result";
if (true) return _result;
 //BA.debugLineNum = 142;BA.debugLine="End Sub";
return null;
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 7;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 9;BA.debugLine="Private RFModel As Map";
_rfmodel = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 10;BA.debugLine="Private RFFeatures As List";
_rffeatures = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 11;BA.debugLine="Private RFTrees As List";
_rftrees = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 13;BA.debugLine="Private NumClasses As Int";
_numclasses = 0;
 //BA.debugLineNum = 14;BA.debugLine="Private NumEncodedFeatures As Int";
_numencodedfeatures = 0;
 //BA.debugLineNum = 16;BA.debugLine="Private IsLoaded As Boolean = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 18;BA.debugLine="End Sub";
return "";
}
}
