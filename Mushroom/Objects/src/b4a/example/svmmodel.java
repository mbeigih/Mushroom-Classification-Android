package b4a.example;


import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.debug.*;

public class svmmodel {
private static svmmodel mostCurrent = new svmmodel();
public static Object getObject() {
    throw new RuntimeException("Code module does not support this method.");
}
 public anywheresoftware.b4a.keywords.Common __c = null;
public static anywheresoftware.b4a.objects.collections.Map _svmdata = null;
public static anywheresoftware.b4a.objects.collections.List _svmfeatures = null;
public static anywheresoftware.b4a.objects.collections.List _supportvectors = null;
public static anywheresoftware.b4a.objects.collections.List _dualcoefficients = null;
public static int _numclasses = 0;
public static int _numencodedfeatures = 0;
public static boolean _isloaded = false;
public static String _kerneltype = "";
public static double _gamma = 0;
public static int _degree = 0;
public static double _coef0 = 0;
public static double _intercept = 0;
public b4a.example.main _main = null;
public b4a.example.rfmodel _rfmodel = null;
public b4a.example.adaboostmodel _adaboostmodel = null;
public b4a.example.xgboostmodel _xgboostmodel = null;
public b4a.example.annmodel _annmodel = null;
public static double  _calculatekernel(anywheresoftware.b4a.BA _ba,double[] _x,anywheresoftware.b4a.objects.collections.List _sv) throws Exception{
double _dot = 0;
double _distance = 0;
int _i = 0;
double _difference = 0;
double _base = 0;
double _result = 0;
double _z = 0;
double _e = 0;
 //BA.debugLineNum = 138;BA.debugLine="Private Sub CalculateKernel(X() As Double, SV As L";
 //BA.debugLineNum = 140;BA.debugLine="Dim Dot As Double = DotProduct(X, SV)";
_dot = _dotproduct(_ba,_x,_sv);
 //BA.debugLineNum = 142;BA.debugLine="Select KernelType";
switch (BA.switchObjectToInt(_kerneltype,"linear","rbf","poly","sigmoid")) {
case 0: {
 //BA.debugLineNum = 146;BA.debugLine="Return Dot";
if (true) return _dot;
 break; }
case 1: {
 //BA.debugLineNum = 150;BA.debugLine="Dim Distance As Double = 0";
_distance = 0;
 //BA.debugLineNum = 152;BA.debugLine="For i = 0 To NumEncodedFeatures - 1";
{
final int step7 = 1;
final int limit7 = (int) (_numencodedfeatures-1);
_i = (int) (0) ;
for (;_i <= limit7 ;_i = _i + step7 ) {
 //BA.debugLineNum = 154;BA.debugLine="Dim Difference As Double = _";
_difference = _x[_i]-(double)(BA.ObjectToNumber(_sv.Get(_i)));
 //BA.debugLineNum = 157;BA.debugLine="Distance = Distance + _                     Di";
_distance = _distance+_difference*_difference;
 }
};
 //BA.debugLineNum = 162;BA.debugLine="Return Power(cE, -Gamma * Distance)'Exp(-Gamma";
if (true) return anywheresoftware.b4a.keywords.Common.Power(anywheresoftware.b4a.keywords.Common.cE,-_gamma*_distance);
 break; }
case 2: {
 //BA.debugLineNum = 166;BA.debugLine="Dim Base As Double = Gamma * Dot + Coef0";
_base = _gamma*_dot+_coef0;
 //BA.debugLineNum = 168;BA.debugLine="Dim Result As Double = 1";
_result = 1;
 //BA.debugLineNum = 170;BA.debugLine="For i = 1 To Degree";
{
final int step15 = 1;
final int limit15 = _degree;
_i = (int) (1) ;
for (;_i <= limit15 ;_i = _i + step15 ) {
 //BA.debugLineNum = 172;BA.debugLine="Result = Result * Base";
_result = _result*_base;
 }
};
 //BA.debugLineNum = 176;BA.debugLine="Return Result";
if (true) return _result;
 break; }
case 3: {
 //BA.debugLineNum = 180;BA.debugLine="Dim Z As Double = Gamma * Dot + Coef0";
_z = _gamma*_dot+_coef0;
 //BA.debugLineNum = 182;BA.debugLine="If Z > 20 Then Return 1";
if (_z>20) { 
if (true) return 1;};
 //BA.debugLineNum = 184;BA.debugLine="If Z < -20 Then Return -1";
if (_z<-20) { 
if (true) return -1;};
 //BA.debugLineNum = 186;BA.debugLine="Dim E As Double = Power(cE, 2*z)'Exp(2 * Z)";
_e = anywheresoftware.b4a.keywords.Common.Power(anywheresoftware.b4a.keywords.Common.cE,2*_z);
 //BA.debugLineNum = 188;BA.debugLine="Return (E - 1) / (E + 1)";
if (true) return (_e-1)/(double)(_e+1);
 break; }
default: {
 //BA.debugLineNum = 192;BA.debugLine="Return 0";
if (true) return 0;
 break; }
}
;
 //BA.debugLineNum = 196;BA.debugLine="End Sub";
return 0;
}
public static double  _decisionfunction(anywheresoftware.b4a.BA _ba,double[] _x) throws Exception{
double _decision = 0;
int _i = 0;
anywheresoftware.b4a.objects.collections.List _sv = null;
double _kernelvalue = 0;
 //BA.debugLineNum = 203;BA.debugLine="Private Sub DecisionFunction(X() As Double) As Dou";
 //BA.debugLineNum = 205;BA.debugLine="Dim Decision As Double = Intercept";
_decision = _intercept;
 //BA.debugLineNum = 207;BA.debugLine="For i = 0 To SupportVectors.Size - 1";
{
final int step2 = 1;
final int limit2 = (int) (_supportvectors.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 209;BA.debugLine="Dim SV As List = SupportVectors.Get(i)";
_sv = new anywheresoftware.b4a.objects.collections.List();
_sv = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_supportvectors.Get(_i)));
 //BA.debugLineNum = 211;BA.debugLine="Dim KernelValue As Double = CalculateKernel(X, S";
_kernelvalue = _calculatekernel(_ba,_x,_sv);
 //BA.debugLineNum = 213;BA.debugLine="Decision = Decision + _             DualCoeffici";
_decision = _decision+(double)(BA.ObjectToNumber(_dualcoefficients.Get(_i)))*_kernelvalue;
 }
};
 //BA.debugLineNum = 218;BA.debugLine="Return Decision";
if (true) return _decision;
 //BA.debugLineNum = 220;BA.debugLine="End Sub";
return 0;
}
public static double  _dotproduct(anywheresoftware.b4a.BA _ba,double[] _x,anywheresoftware.b4a.objects.collections.List _sv) throws Exception{
double _result = 0;
int _i = 0;
 //BA.debugLineNum = 119;BA.debugLine="Private Sub DotProduct(X() As Double, SV As List)";
 //BA.debugLineNum = 121;BA.debugLine="Dim Result As Double = 0";
_result = 0;
 //BA.debugLineNum = 123;BA.debugLine="For i = 0 To NumEncodedFeatures - 1";
{
final int step2 = 1;
final int limit2 = (int) (_numencodedfeatures-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 125;BA.debugLine="Result = Result + X(i) * SV.Get(i)";
_result = _result+_x[_i]*(double)(BA.ObjectToNumber(_sv.Get(_i)));
 }
};
 //BA.debugLineNum = 129;BA.debugLine="Return Result";
if (true) return _result;
 //BA.debugLineNum = 131;BA.debugLine="End Sub";
return 0;
}
public static double[]  _encodeinput(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _x = null;
int _i = 0;
anywheresoftware.b4a.objects.collections.Map _info = null;
anywheresoftware.b4a.objects.collections.List _categories = null;
int _offset = 0;
String _inputvalue = "";
int _categoryindex = 0;
 //BA.debugLineNum = 78;BA.debugLine="Private Sub EncodeInput(InputValues As List) As Do";
 //BA.debugLineNum = 80;BA.debugLine="Dim X(NumEncodedFeatures) As Double";
_x = new double[_numencodedfeatures];
;
 //BA.debugLineNum = 82;BA.debugLine="For i = 0 To SVMFeatures.Size - 1";
{
final int step2 = 1;
final int limit2 = (int) (_svmfeatures.getSize()-1);
_i = (int) (0) ;
for (;_i <= limit2 ;_i = _i + step2 ) {
 //BA.debugLineNum = 84;BA.debugLine="Dim Info As Map = SVMFeatures.Get(i)";
_info = new anywheresoftware.b4a.objects.collections.Map();
_info = (anywheresoftware.b4a.objects.collections.Map) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.Map(), (java.util.Map)(_svmfeatures.Get(_i)));
 //BA.debugLineNum = 86;BA.debugLine="Dim Categories As List = Info.Get(\"categories\")";
_categories = new anywheresoftware.b4a.objects.collections.List();
_categories = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_info.Get((Object)("categories"))));
 //BA.debugLineNum = 88;BA.debugLine="Dim Offset As Int = Info.Get(\"offset\")";
_offset = (int)(BA.ObjectToNumber(_info.Get((Object)("offset"))));
 //BA.debugLineNum = 90;BA.debugLine="Dim InputValue As String = InputValues.Get(i)";
_inputvalue = BA.ObjectToString(_inputvalues.Get(_i));
 //BA.debugLineNum = 93;BA.debugLine="If InputValue = \"\" Or InputValue = \"?\" Then";
if ((_inputvalue).equals("") || (_inputvalue).equals("?")) { 
 //BA.debugLineNum = 95;BA.debugLine="InputValue = Info.Get(\"fill_value\")";
_inputvalue = BA.ObjectToString(_info.Get((Object)("fill_value")));
 };
 //BA.debugLineNum = 99;BA.debugLine="Dim CategoryIndex As Int = Categories.IndexOf(In";
_categoryindex = _categories.IndexOf((Object)(_inputvalue));
 //BA.debugLineNum = 102;BA.debugLine="If CategoryIndex >= 0 Then";
if (_categoryindex>=0) { 
 //BA.debugLineNum = 104;BA.debugLine="X(Offset + CategoryIndex) = 1";
_x[(int) (_offset+_categoryindex)] = 1;
 };
 }
};
 //BA.debugLineNum = 110;BA.debugLine="Return X";
if (true) return _x;
 //BA.debugLineNum = 112;BA.debugLine="End Sub";
return null;
}
public static String  _loadmodel(anywheresoftware.b4a.BA _ba,String _filedir,String _filename) throws Exception{
anywheresoftware.b4a.objects.collections.JSONParser _parser = null;
anywheresoftware.b4a.objects.collections.List _classes = null;
 //BA.debugLineNum = 33;BA.debugLine="Public Sub LoadModel(FileDir As String, FileName A";
 //BA.debugLineNum = 35;BA.debugLine="IsLoaded = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 37;BA.debugLine="Dim Parser As JSONParser";
_parser = new anywheresoftware.b4a.objects.collections.JSONParser();
 //BA.debugLineNum = 39;BA.debugLine="Parser.Initialize(File.ReadString(FileDir, FileNa";
_parser.Initialize(anywheresoftware.b4a.keywords.Common.File.ReadString(_filedir,_filename));
 //BA.debugLineNum = 41;BA.debugLine="SVMData = Parser.NextObject";
_svmdata = _parser.NextObject();
 //BA.debugLineNum = 43;BA.debugLine="SVMFeatures = SVMData.Get(\"features\")";
_svmfeatures = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_svmdata.Get((Object)("features"))));
 //BA.debugLineNum = 45;BA.debugLine="SupportVectors = SVMData.Get(\"support_vectors\")";
_supportvectors = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_svmdata.Get((Object)("support_vectors"))));
 //BA.debugLineNum = 47;BA.debugLine="DualCoefficients = SVMData.Get(\"dual_coef\")";
_dualcoefficients = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_svmdata.Get((Object)("dual_coef"))));
 //BA.debugLineNum = 49;BA.debugLine="KernelType = SVMData.Get(\"kernel\")";
_kerneltype = BA.ObjectToString(_svmdata.Get((Object)("kernel")));
 //BA.debugLineNum = 51;BA.debugLine="Gamma = SVMData.Get(\"gamma\")";
_gamma = (double)(BA.ObjectToNumber(_svmdata.Get((Object)("gamma"))));
 //BA.debugLineNum = 53;BA.debugLine="Degree = SVMData.Get(\"degree\")";
_degree = (int)(BA.ObjectToNumber(_svmdata.Get((Object)("degree"))));
 //BA.debugLineNum = 55;BA.debugLine="Coef0 = SVMData.Get(\"coef0\")";
_coef0 = (double)(BA.ObjectToNumber(_svmdata.Get((Object)("coef0"))));
 //BA.debugLineNum = 57;BA.debugLine="Intercept = SVMData.Get(\"intercept\")";
_intercept = (double)(BA.ObjectToNumber(_svmdata.Get((Object)("intercept"))));
 //BA.debugLineNum = 59;BA.debugLine="NumEncodedFeatures = SVMData.Get(\"n_encoded_featu";
_numencodedfeatures = (int)(BA.ObjectToNumber(_svmdata.Get((Object)("n_encoded_features"))));
 //BA.debugLineNum = 61;BA.debugLine="Dim Classes As List = SVMData.Get(\"classes\")";
_classes = new anywheresoftware.b4a.objects.collections.List();
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_svmdata.Get((Object)("classes"))));
 //BA.debugLineNum = 63;BA.debugLine="NumClasses = Classes.Size";
_numclasses = _classes.getSize();
 //BA.debugLineNum = 65;BA.debugLine="IsLoaded = True";
_isloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 67;BA.debugLine="Log(\"SVM model loaded successfully.\")";
anywheresoftware.b4a.keywords.Common.LogImpl("81310754","SVM model loaded successfully.",0);
 //BA.debugLineNum = 68;BA.debugLine="Log(\"Kernel: \" & KernelType)";
anywheresoftware.b4a.keywords.Common.LogImpl("81310755","Kernel: "+_kerneltype,0);
 //BA.debugLineNum = 69;BA.debugLine="Log(\"Support vectors: \" & SupportVectors.Size)";
anywheresoftware.b4a.keywords.Common.LogImpl("81310756","Support vectors: "+BA.NumberToString(_supportvectors.getSize()),0);
 //BA.debugLineNum = 71;BA.debugLine="End Sub";
return "";
}
public static String  _predict(anywheresoftware.b4a.BA _ba,anywheresoftware.b4a.objects.collections.List _inputvalues) throws Exception{
double[] _x = null;
double _decision = 0;
anywheresoftware.b4a.objects.collections.List _classes = null;
int _predictedclass = 0;
String _classname = "";
String _result = "";
 //BA.debugLineNum = 227;BA.debugLine="Public Sub Predict(InputValues As List) As String";
 //BA.debugLineNum = 229;BA.debugLine="If IsLoaded = False Then";
if (_isloaded==anywheresoftware.b4a.keywords.Common.False) { 
 //BA.debugLineNum = 231;BA.debugLine="Return \"ERROR: SVM model not loaded\"";
if (true) return "ERROR: SVM model not loaded";
 };
 //BA.debugLineNum = 235;BA.debugLine="If InputValues.Size <> SVMFeatures.Size Then";
if (_inputvalues.getSize()!=_svmfeatures.getSize()) { 
 //BA.debugLineNum = 237;BA.debugLine="Return \"ERROR: Expected \" & SVMFeatures.Size & \"";
if (true) return "ERROR: Expected "+BA.NumberToString(_svmfeatures.getSize())+" features";
 };
 //BA.debugLineNum = 242;BA.debugLine="Dim X() As Double = EncodeInput(InputValues)";
_x = _encodeinput(_ba,_inputvalues);
 //BA.debugLineNum = 245;BA.debugLine="Dim Decision As Double = DecisionFunction(X)";
_decision = _decisionfunction(_ba,_x);
 //BA.debugLineNum = 247;BA.debugLine="Dim Classes As List = SVMData.Get(\"classes\")";
_classes = new anywheresoftware.b4a.objects.collections.List();
_classes = (anywheresoftware.b4a.objects.collections.List) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.collections.List(), (java.util.List)(_svmdata.Get((Object)("classes"))));
 //BA.debugLineNum = 249;BA.debugLine="Dim PredictedClass As Int";
_predictedclass = 0;
 //BA.debugLineNum = 255;BA.debugLine="If Decision > 0 Then";
if (_decision>0) { 
 //BA.debugLineNum = 257;BA.debugLine="PredictedClass = Classes.Get(1)";
_predictedclass = (int)(BA.ObjectToNumber(_classes.Get((int) (1))));
 }else {
 //BA.debugLineNum = 261;BA.debugLine="PredictedClass = Classes.Get(0)";
_predictedclass = (int)(BA.ObjectToNumber(_classes.Get((int) (0))));
 };
 //BA.debugLineNum = 265;BA.debugLine="Dim ClassName As String";
_classname = "";
 //BA.debugLineNum = 267;BA.debugLine="If PredictedClass = 0 Then";
if (_predictedclass==0) { 
 //BA.debugLineNum = 269;BA.debugLine="ClassName = \"Edible\"";
_classname = "Edible";
 }else {
 //BA.debugLineNum = 273;BA.debugLine="ClassName = \"Poisonous\"";
_classname = "Poisonous";
 };
 //BA.debugLineNum = 277;BA.debugLine="Dim Result As String";
_result = "";
 //BA.debugLineNum = 279;BA.debugLine="Result = \"Predicted class: \" & ClassName & CRLF";
_result = "Predicted class: "+_classname+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 281;BA.debugLine="Result = Result & \"Class code: \" & PredictedClass";
_result = _result+"Class code: "+BA.NumberToString(_predictedclass)+anywheresoftware.b4a.keywords.Common.CRLF;
 //BA.debugLineNum = 283;BA.debugLine="Result = Result & \"Decision function: \" & _";
_result = _result+"Decision function: "+anywheresoftware.b4a.keywords.Common.NumberFormat(_decision,(int) (1),(int) (8));
 //BA.debugLineNum = 286;BA.debugLine="Log(Result)";
anywheresoftware.b4a.keywords.Common.LogImpl("81638459",_result,0);
 //BA.debugLineNum = 288;BA.debugLine="Return Result";
if (true) return _result;
 //BA.debugLineNum = 290;BA.debugLine="End Sub";
return "";
}
public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 8;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 10;BA.debugLine="Private SVMData As Map";
_svmdata = new anywheresoftware.b4a.objects.collections.Map();
 //BA.debugLineNum = 12;BA.debugLine="Private SVMFeatures As List";
_svmfeatures = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 13;BA.debugLine="Private SupportVectors As List";
_supportvectors = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 14;BA.debugLine="Private DualCoefficients As List";
_dualcoefficients = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 16;BA.debugLine="Private NumClasses As Int";
_numclasses = 0;
 //BA.debugLineNum = 17;BA.debugLine="Private NumEncodedFeatures As Int";
_numencodedfeatures = 0;
 //BA.debugLineNum = 18;BA.debugLine="Private IsLoaded As Boolean = False";
_isloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 20;BA.debugLine="Private KernelType As String";
_kerneltype = "";
 //BA.debugLineNum = 21;BA.debugLine="Private Gamma As Double";
_gamma = 0;
 //BA.debugLineNum = 22;BA.debugLine="Private Degree As Int";
_degree = 0;
 //BA.debugLineNum = 23;BA.debugLine="Private Coef0 As Double";
_coef0 = 0;
 //BA.debugLineNum = 24;BA.debugLine="Private Intercept As Double";
_intercept = 0;
 //BA.debugLineNum = 26;BA.debugLine="End Sub";
return "";
}
}
