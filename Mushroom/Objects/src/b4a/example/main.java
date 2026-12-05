package b4a.example;


import anywheresoftware.b4a.B4AMenuItem;
import android.app.Activity;
import android.os.Bundle;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.BALayout;
import anywheresoftware.b4a.B4AActivity;
import anywheresoftware.b4a.ObjectWrapper;
import anywheresoftware.b4a.objects.ActivityWrapper;
import java.lang.reflect.InvocationTargetException;
import anywheresoftware.b4a.B4AUncaughtException;
import anywheresoftware.b4a.debug.*;
import java.lang.ref.WeakReference;

public class main extends Activity implements B4AActivity{
	public static main mostCurrent;
	static boolean afterFirstLayout;
	static boolean isFirst = true;
    private static boolean processGlobalsRun = false;
	BALayout layout;
	public static BA processBA;
	BA activityBA;
    ActivityWrapper _activity;
    java.util.ArrayList<B4AMenuItem> menuItems;
	public static final boolean fullScreen = false;
	public static final boolean includeTitle = true;
    public static WeakReference<Activity> previousOne;
    public static boolean dontPause;

	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
        mostCurrent = this;
		if (processBA == null) {
			processBA = new BA(this.getApplicationContext(), null, null, "b4a.example", "b4a.example.main");
			processBA.loadHtSubs(this.getClass());
	        float deviceScale = getApplicationContext().getResources().getDisplayMetrics().density;
	        BALayout.setDeviceScale(deviceScale);
            
		}
		else if (previousOne != null) {
			Activity p = previousOne.get();
			if (p != null && p != this) {
                BA.LogInfo("Killing previous instance (main).");
				p.finish();
			}
		}
        processBA.setActivityPaused(true);
        processBA.runHook("oncreate", this, null);
		if (!includeTitle) {
        	this.getWindow().requestFeature(android.view.Window.FEATURE_NO_TITLE);
        }
        if (fullScreen) {
        	getWindow().setFlags(android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN,   
        			android.view.WindowManager.LayoutParams.FLAG_FULLSCREEN);
        }
		
        processBA.sharedProcessBA.activityBA = null;
		layout = new BALayout(this);
		setContentView(layout);
		afterFirstLayout = false;
        WaitForLayout wl = new WaitForLayout();
        if (anywheresoftware.b4a.objects.ServiceHelper.StarterHelper.startFromActivity(this, processBA, wl, true))
		    BA.handler.postDelayed(wl, 5);

	}
	static class WaitForLayout implements Runnable {
		public void run() {
			if (afterFirstLayout)
				return;
			if (mostCurrent == null)
				return;
            
			if (mostCurrent.layout.getWidth() == 0) {
				BA.handler.postDelayed(this, 5);
				return;
			}
			mostCurrent.layout.getLayoutParams().height = mostCurrent.layout.getHeight();
			mostCurrent.layout.getLayoutParams().width = mostCurrent.layout.getWidth();
			afterFirstLayout = true;
			mostCurrent.afterFirstLayout();
		}
	}
	private void afterFirstLayout() {
        if (this != mostCurrent)
			return;
		activityBA = new BA(this, layout, processBA, "b4a.example", "b4a.example.main");
        
        processBA.sharedProcessBA.activityBA = new java.lang.ref.WeakReference<BA>(activityBA);
        anywheresoftware.b4a.objects.ViewWrapper.lastId = 0;
        _activity = new ActivityWrapper(activityBA, "activity");
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (BA.isShellModeRuntimeCheck(processBA)) {
			if (isFirst)
				processBA.raiseEvent2(null, true, "SHELL", false);
			processBA.raiseEvent2(null, true, "CREATE", true, "b4a.example.main", processBA, activityBA, _activity, anywheresoftware.b4a.keywords.Common.Density, mostCurrent);
			_activity.reinitializeForShell(activityBA, "activity");
		}
        initializeProcessGlobals();		
        initializeGlobals();
        
        BA.LogInfo("** Activity (main) Create " + (isFirst ? "(first time)" : "") + " **");
        processBA.raiseEvent2(null, true, "activity_create", false, isFirst);
		isFirst = false;
		if (this != mostCurrent)
			return;
        processBA.setActivityPaused(false);
        BA.LogInfo("** Activity (main) Resume **");
        processBA.raiseEvent(null, "activity_resume");
        if (android.os.Build.VERSION.SDK_INT >= 11) {
			try {
				android.app.Activity.class.getMethod("invalidateOptionsMenu").invoke(this,(Object[]) null);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}
	public void addMenuItem(B4AMenuItem item) {
		if (menuItems == null)
			menuItems = new java.util.ArrayList<B4AMenuItem>();
		menuItems.add(item);
	}
	@Override
	public boolean onCreateOptionsMenu(android.view.Menu menu) {
		super.onCreateOptionsMenu(menu);
        try {
            if (processBA.subExists("activity_actionbarhomeclick")) {
                Class.forName("android.app.ActionBar").getMethod("setHomeButtonEnabled", boolean.class).invoke(
                    getClass().getMethod("getActionBar").invoke(this), true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (processBA.runHook("oncreateoptionsmenu", this, new Object[] {menu}))
            return true;
		if (menuItems == null)
			return false;
		for (B4AMenuItem bmi : menuItems) {
			android.view.MenuItem mi = menu.add(bmi.title);
			if (bmi.drawable != null)
				mi.setIcon(bmi.drawable);
            if (android.os.Build.VERSION.SDK_INT >= 11) {
				try {
                    if (bmi.addToBar) {
				        android.view.MenuItem.class.getMethod("setShowAsAction", int.class).invoke(mi, 1);
                    }
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			mi.setOnMenuItemClickListener(new B4AMenuItemsClickListener(bmi.eventName.toLowerCase(BA.cul)));
		}
        
		return true;
	}   
 @Override
 public boolean onOptionsItemSelected(android.view.MenuItem item) {
    if (item.getItemId() == 16908332) {
        processBA.raiseEvent(null, "activity_actionbarhomeclick");
        return true;
    }
    else
        return super.onOptionsItemSelected(item); 
}
@Override
 public boolean onPrepareOptionsMenu(android.view.Menu menu) {
    super.onPrepareOptionsMenu(menu);
    processBA.runHook("onprepareoptionsmenu", this, new Object[] {menu});
    return true;
    
 }
 protected void onStart() {
    super.onStart();
    processBA.runHook("onstart", this, null);
}
 protected void onStop() {
    super.onStop();
    processBA.runHook("onstop", this, null);
}
    public void onWindowFocusChanged(boolean hasFocus) {
       super.onWindowFocusChanged(hasFocus);
       if (processBA.subExists("activity_windowfocuschanged"))
           processBA.raiseEvent2(null, true, "activity_windowfocuschanged", false, hasFocus);
    }
	private class B4AMenuItemsClickListener implements android.view.MenuItem.OnMenuItemClickListener {
		private final String eventName;
		public B4AMenuItemsClickListener(String eventName) {
			this.eventName = eventName;
		}
		public boolean onMenuItemClick(android.view.MenuItem item) {
			processBA.raiseEventFromUI(item.getTitle(), eventName + "_click");
			return true;
		}
	}
    public static Class<?> getObject() {
		return main.class;
	}
    private Boolean onKeySubExist = null;
    private Boolean onKeyUpSubExist = null;
	@Override
	public boolean onKeyDown(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeydown", this, new Object[] {keyCode, event}))
            return true;
		if (onKeySubExist == null)
			onKeySubExist = processBA.subExists("activity_keypress");
		if (onKeySubExist) {
			if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK &&
					android.os.Build.VERSION.SDK_INT >= 18) {
				HandleKeyDelayed hk = new HandleKeyDelayed();
				hk.kc = keyCode;
				BA.handler.post(hk);
				return true;
			}
			else {
				boolean res = new HandleKeyDelayed().runDirectly(keyCode);
				if (res)
					return true;
			}
		}
		return super.onKeyDown(keyCode, event);
	}
	private class HandleKeyDelayed implements Runnable {
		int kc;
		public void run() {
			runDirectly(kc);
		}
		public boolean runDirectly(int keyCode) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keypress", false, keyCode);
			if (res == null || res == true) {
                return true;
            }
            else if (keyCode == anywheresoftware.b4a.keywords.constants.KeyCodes.KEYCODE_BACK) {
				finish();
				return true;
			}
            return false;
		}
		
	}
    @Override
	public boolean onKeyUp(int keyCode, android.view.KeyEvent event) {
        if (processBA.runHook("onkeyup", this, new Object[] {keyCode, event}))
            return true;
		if (onKeyUpSubExist == null)
			onKeyUpSubExist = processBA.subExists("activity_keyup");
		if (onKeyUpSubExist) {
			Boolean res =  (Boolean)processBA.raiseEvent2(_activity, false, "activity_keyup", false, keyCode);
			if (res == null || res == true)
				return true;
		}
		return super.onKeyUp(keyCode, event);
	}
	@Override
	public void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
		this.setIntent(intent);
        processBA.runHook("onnewintent", this, new Object[] {intent});
	}
    @Override 
	public void onPause() {
		super.onPause();
        if (_activity == null)
            return;
        if (this != mostCurrent)
			return;
		anywheresoftware.b4a.Msgbox.dismiss(true);
        if (!dontPause)
            BA.LogInfo("** Activity (main) Pause, UserClosed = " + activityBA.activity.isFinishing() + " **");
        else
            BA.LogInfo("** Activity (main) Pause event (activity is not paused). **");
        if (mostCurrent != null)
            processBA.raiseEvent2(_activity, true, "activity_pause", false, activityBA.activity.isFinishing());		
        if (!dontPause) {
            processBA.setActivityPaused(true);
            mostCurrent = null;
        }

        if (!activityBA.activity.isFinishing())
			previousOne = new WeakReference<Activity>(this);
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        processBA.runHook("onpause", this, null);
	}

	@Override
	public void onDestroy() {
        super.onDestroy();
		previousOne = null;
        processBA.runHook("ondestroy", this, null);
	}
    @Override 
	public void onResume() {
		super.onResume();
        mostCurrent = this;
        anywheresoftware.b4a.Msgbox.isDismissing = false;
        if (activityBA != null) { //will be null during activity create (which waits for AfterLayout).
        	ResumeMessage rm = new ResumeMessage(mostCurrent);
        	BA.handler.post(rm);
        }
        processBA.runHook("onresume", this, null);
	}
    private static class ResumeMessage implements Runnable {
    	private final WeakReference<Activity> activity;
    	public ResumeMessage(Activity activity) {
    		this.activity = new WeakReference<Activity>(activity);
    	}
		public void run() {
            main mc = mostCurrent;
			if (mc == null || mc != activity.get())
				return;
			processBA.setActivityPaused(false);
            BA.LogInfo("** Activity (main) Resume **");
            if (mc != mostCurrent)
                return;
		    processBA.raiseEvent(mc._activity, "activity_resume", (Object[])null);
		}
    }
	@Override
	protected void onActivityResult(int requestCode, int resultCode,
	      android.content.Intent data) {
		processBA.onActivityResult(requestCode, resultCode, data);
        processBA.runHook("onactivityresult", this, new Object[] {requestCode, resultCode});
	}
	private static void initializeGlobals() {
		processBA.raiseEvent2(null, true, "globals", false, (Object[])null);
	}
    public void onRequestPermissionsResult(int requestCode,
        String permissions[], int[] grantResults) {
        for (int i = 0;i < permissions.length;i++) {
            Object[] o = new Object[] {permissions[i], grantResults[i] == 0};
            processBA.raiseEventFromDifferentThread(null,null, 0, "activity_permissionresult", true, o);
        }
            
    }

public anywheresoftware.b4a.keywords.Common __c = null;
public anywheresoftware.b4a.objects.ScrollViewWrapper _sv = null;
public anywheresoftware.b4a.objects.ButtonWrapper _btnpredict = null;
public anywheresoftware.b4a.objects.LabelWrapper _lblresult = null;
public static String[] _featurenames = null;
public static String[] _featureoptions = null;
public static String[] _selected = null;
public static int _contentheight = 0;
public static boolean _xgbloaded = false;
public static boolean _adaloaded = false;
public static boolean _annloaded = false;
public static boolean _rfloaded = false;
public static boolean _svmloaded = false;
public b4a.example.rfmodel _rfmodel = null;
public b4a.example.svmmodel _svmmodel = null;
public b4a.example.adaboostmodel _adaboostmodel = null;
public b4a.example.xgboostmodel _xgboostmodel = null;
public b4a.example.annmodel _annmodel = null;

public static boolean isAnyActivityVisible() {
    boolean vis = false;
vis = vis | (main.mostCurrent != null);
return vis;}
public static String  _activity_create(boolean _firsttime) throws Exception{
 //BA.debugLineNum = 32;BA.debugLine="Sub Activity_Create(FirstTime As Boolean)";
 //BA.debugLineNum = 34;BA.debugLine="Activity.Title = \"Mushroom Classification\"";
mostCurrent._activity.setTitle(BA.ObjectToCharSequence("Mushroom Classification"));
 //BA.debugLineNum = 35;BA.debugLine="Activity.Color = Colors.White";
mostCurrent._activity.setColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 37;BA.debugLine="InitializeFeatures";
_initializefeatures();
 //BA.debugLineNum = 38;BA.debugLine="CreateInterface";
_createinterface();
 //BA.debugLineNum = 39;BA.debugLine="LoadAllModels";
_loadallmodels();
 //BA.debugLineNum = 44;BA.debugLine="End Sub";
return "";
}
public static String  _btnpredict_click() throws Exception{
anywheresoftware.b4a.objects.collections.List _inputvalues = null;
int _i = 0;
anywheresoftware.b4a.keywords.StringBuilderWrapper _result = null;
int _xgbclass = 0;
int _adaclass = 0;
int _annclass = 0;
 //BA.debugLineNum = 221;BA.debugLine="Sub btnPredict_Click";
 //BA.debugLineNum = 227;BA.debugLine="Dim InputValues As List";
_inputvalues = new anywheresoftware.b4a.objects.collections.List();
 //BA.debugLineNum = 228;BA.debugLine="InputValues.Initialize";
_inputvalues.Initialize();
 //BA.debugLineNum = 230;BA.debugLine="For i = 0 To 21";
{
final int step3 = 1;
final int limit3 = (int) (21);
_i = (int) (0) ;
for (;_i <= limit3 ;_i = _i + step3 ) {
 //BA.debugLineNum = 232;BA.debugLine="If Selected(i) = \"\" Then";
if ((mostCurrent._selected[_i]).equals("")) { 
 //BA.debugLineNum = 233;BA.debugLine="lblResult.Text = \"Please select all 22 features";
mostCurrent._lblresult.setText(BA.ObjectToCharSequence("Please select all 22 features."));
 //BA.debugLineNum = 234;BA.debugLine="Return";
if (true) return "";
 };
 //BA.debugLineNum = 237;BA.debugLine="InputValues.Add(Selected(i))";
_inputvalues.Add((Object)(mostCurrent._selected[_i]));
 }
};
 //BA.debugLineNum = 245;BA.debugLine="Dim Result As StringBuilder";
_result = new anywheresoftware.b4a.keywords.StringBuilderWrapper();
 //BA.debugLineNum = 246;BA.debugLine="Result.Initialize";
_result.Initialize();
 //BA.debugLineNum = 248;BA.debugLine="Result.Append(\"MUSHROOM CLASSIFICATION\")";
_result.Append("MUSHROOM CLASSIFICATION");
 //BA.debugLineNum = 249;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 250;BA.debugLine="Result.Append(\"==============================\")";
_result.Append("==============================");
 //BA.debugLineNum = 251;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 257;BA.debugLine="If XGBLoaded Then";
if (_xgbloaded) { 
 //BA.debugLineNum = 259;BA.debugLine="Dim XGBClass As Int";
_xgbclass = 0;
 //BA.debugLineNum = 260;BA.debugLine="XGBClass = XGBoostModel.Predict(InputValues)";
_xgbclass = mostCurrent._xgboostmodel._predict /*int*/ (mostCurrent.activityBA,_inputvalues);
 //BA.debugLineNum = 262;BA.debugLine="Result.Append(\"XGBoost\").Append(CRLF)";
_result.Append("XGBoost").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 264;BA.debugLine="If XGBClass >= 0 Then";
if (_xgbclass>=0) { 
 //BA.debugLineNum = 266;BA.debugLine="Result.Append(\"Prediction: \")";
_result.Append("Prediction: ");
 //BA.debugLineNum = 267;BA.debugLine="Result.Append(XGBoostModel.GetPredictedLabel)";
_result.Append(mostCurrent._xgboostmodel._getpredictedlabel /*String*/ (mostCurrent.activityBA));
 //BA.debugLineNum = 268;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 270;BA.debugLine="Result.Append(\"P(Edible): \")";
_result.Append("P(Edible): ");
 //BA.debugLineNum = 271;BA.debugLine="Result.Append(NumberFormat( _                 X";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._xgboostmodel._getprobabilityedible /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 //BA.debugLineNum = 273;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 275;BA.debugLine="Result.Append(\"P(Poisonous): \")";
_result.Append("P(Poisonous): ");
 //BA.debugLineNum = 276;BA.debugLine="Result.Append(NumberFormat( _                 X";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._xgboostmodel._getprobabilitypoisonous /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 }else {
 //BA.debugLineNum = 280;BA.debugLine="Result.Append(\"Prediction failed\")";
_result.Append("Prediction failed");
 };
 //BA.debugLineNum = 283;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 }else {
 //BA.debugLineNum = 286;BA.debugLine="Result.Append(\"XGBoost: Model not loaded\")";
_result.Append("XGBoost: Model not loaded");
 //BA.debugLineNum = 287;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 };
 //BA.debugLineNum = 294;BA.debugLine="If AdaLoaded Then";
if (_adaloaded) { 
 //BA.debugLineNum = 296;BA.debugLine="Dim AdaClass As Int";
_adaclass = 0;
 //BA.debugLineNum = 297;BA.debugLine="AdaClass = AdaBoostModel.Predict(InputValues)";
_adaclass = mostCurrent._adaboostmodel._predict /*int*/ (mostCurrent.activityBA,_inputvalues);
 //BA.debugLineNum = 299;BA.debugLine="Result.Append(\"AdaBoost\").Append(CRLF)";
_result.Append("AdaBoost").Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 301;BA.debugLine="If AdaClass >= 0 Then";
if (_adaclass>=0) { 
 //BA.debugLineNum = 303;BA.debugLine="Result.Append(\"Prediction: \")";
_result.Append("Prediction: ");
 //BA.debugLineNum = 304;BA.debugLine="Result.Append(AdaBoostModel.GetPredictedLabel)";
_result.Append(mostCurrent._adaboostmodel._getpredictedlabel /*String*/ (mostCurrent.activityBA));
 //BA.debugLineNum = 305;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 307;BA.debugLine="Result.Append(\"P(Edible): \")";
_result.Append("P(Edible): ");
 //BA.debugLineNum = 308;BA.debugLine="Result.Append(NumberFormat( _                 A";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._adaboostmodel._getprobabilityedible /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 //BA.debugLineNum = 310;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 312;BA.debugLine="Result.Append(\"P(Poisonous): \")";
_result.Append("P(Poisonous): ");
 //BA.debugLineNum = 313;BA.debugLine="Result.Append(NumberFormat( _                 A";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._adaboostmodel._getprobabilitypoisonous /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 }else {
 //BA.debugLineNum = 317;BA.debugLine="Result.Append(\"Prediction failed\")";
_result.Append("Prediction failed");
 };
 //BA.debugLineNum = 320;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 }else {
 //BA.debugLineNum = 323;BA.debugLine="Result.Append(\"AdaBoost: Model not loaded\")";
_result.Append("AdaBoost: Model not loaded");
 //BA.debugLineNum = 324;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 };
 //BA.debugLineNum = 331;BA.debugLine="If ANNLoaded Then";
if (_annloaded) { 
 //BA.debugLineNum = 333;BA.debugLine="Dim ANNClass As Int";
_annclass = 0;
 //BA.debugLineNum = 334;BA.debugLine="ANNClass = ANNModel.Predict(InputValues)";
_annclass = mostCurrent._annmodel._predict /*int*/ (mostCurrent.activityBA,_inputvalues);
 //BA.debugLineNum = 336;BA.debugLine="Result.Append(\"Artificial Neural Network\")";
_result.Append("Artificial Neural Network");
 //BA.debugLineNum = 337;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 339;BA.debugLine="If ANNClass >= 0 Then";
if (_annclass>=0) { 
 //BA.debugLineNum = 341;BA.debugLine="Result.Append(\"Prediction: \")";
_result.Append("Prediction: ");
 //BA.debugLineNum = 342;BA.debugLine="Result.Append(ANNModel.GetPredictedLabel)";
_result.Append(mostCurrent._annmodel._getpredictedlabel /*String*/ (mostCurrent.activityBA));
 //BA.debugLineNum = 343;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 345;BA.debugLine="Result.Append(\"P(Edible): \")";
_result.Append("P(Edible): ");
 //BA.debugLineNum = 346;BA.debugLine="Result.Append(NumberFormat( _                 A";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._annmodel._getprobabilityedible /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 //BA.debugLineNum = 348;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 350;BA.debugLine="Result.Append(\"P(Poisonous): \")";
_result.Append("P(Poisonous): ");
 //BA.debugLineNum = 351;BA.debugLine="Result.Append(NumberFormat( _                 A";
_result.Append(anywheresoftware.b4a.keywords.Common.NumberFormat(mostCurrent._annmodel._getprobabilitypoisonous /*double*/ (mostCurrent.activityBA),(int) (1),(int) (4)));
 }else {
 //BA.debugLineNum = 355;BA.debugLine="Result.Append(\"Prediction failed\")";
_result.Append("Prediction failed");
 };
 //BA.debugLineNum = 358;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 }else {
 //BA.debugLineNum = 361;BA.debugLine="Result.Append(\"ANN: Model not loaded\")";
_result.Append("ANN: Model not loaded");
 //BA.debugLineNum = 362;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 };
 //BA.debugLineNum = 369;BA.debugLine="If RFLoaded Then";
if (_rfloaded) { 
 //BA.debugLineNum = 371;BA.debugLine="Result.Append(\"Random Forest\")";
_result.Append("Random Forest");
 //BA.debugLineNum = 372;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 374;BA.debugLine="Result.Append(RFModel.Predict(InputValues))";
_result.Append(mostCurrent._rfmodel._predict /*String*/ (mostCurrent.activityBA,_inputvalues));
 //BA.debugLineNum = 375;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 }else {
 //BA.debugLineNum = 378;BA.debugLine="Result.Append(\"Random Forest: Model not loaded\")";
_result.Append("Random Forest: Model not loaded");
 //BA.debugLineNum = 379;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 };
 //BA.debugLineNum = 386;BA.debugLine="If SVMLoaded Then";
if (_svmloaded) { 
 //BA.debugLineNum = 388;BA.debugLine="Result.Append(\"Support Vector Machine\")";
_result.Append("Support Vector Machine");
 //BA.debugLineNum = 389;BA.debugLine="Result.Append(CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF);
 //BA.debugLineNum = 391;BA.debugLine="Result.Append(SVMModel.Predict(InputValues))";
_result.Append(mostCurrent._svmmodel._predict /*String*/ (mostCurrent.activityBA,_inputvalues));
 //BA.debugLineNum = 392;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 }else {
 //BA.debugLineNum = 395;BA.debugLine="Result.Append(\"SVM: Model not loaded\")";
_result.Append("SVM: Model not loaded");
 //BA.debugLineNum = 396;BA.debugLine="Result.Append(CRLF & CRLF)";
_result.Append(anywheresoftware.b4a.keywords.Common.CRLF+anywheresoftware.b4a.keywords.Common.CRLF);
 };
 //BA.debugLineNum = 403;BA.debugLine="Log(Result.ToString)";
anywheresoftware.b4a.keywords.Common.LogImpl("8393398",_result.ToString(),0);
 //BA.debugLineNum = 405;BA.debugLine="Msgbox2Async( _         Result.ToString, _";
anywheresoftware.b4a.keywords.Common.Msgbox2Async(BA.ObjectToCharSequence(_result.ToString()),BA.ObjectToCharSequence("Mushroom Prediction Results"),"Close","","",(anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.drawable.CanvasWrapper.BitmapWrapper(), (android.graphics.Bitmap)(anywheresoftware.b4a.keywords.Common.Null)),processBA,anywheresoftware.b4a.keywords.Common.False);
 //BA.debugLineNum = 410;BA.debugLine="End Sub";
return "";
}
public static String  _createinterface() throws Exception{
int _y = 0;
int _i = 0;
anywheresoftware.b4a.objects.LabelWrapper _lbl = null;
String[] _options = null;
anywheresoftware.b4a.objects.PanelWrapper _featurepanel = null;
int _j = 0;
String[] _parts = null;
anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper _rb = null;
 //BA.debugLineNum = 106;BA.debugLine="Sub CreateInterface";
 //BA.debugLineNum = 108;BA.debugLine="sv.Initialize(0)";
mostCurrent._sv.Initialize(mostCurrent.activityBA,(int) (0));
 //BA.debugLineNum = 109;BA.debugLine="Activity.AddView(sv, 0, 0, Activity.Width, Activi";
mostCurrent._activity.AddView((android.view.View)(mostCurrent._sv.getObject()),(int) (0),(int) (0),mostCurrent._activity.getWidth(),(int) (mostCurrent._activity.getHeight()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (105))));
 //BA.debugLineNum = 111;BA.debugLine="Dim y As Int = 10dip";
_y = anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10));
 //BA.debugLineNum = 113;BA.debugLine="For i = 0 To 21";
{
final int step4 = 1;
final int limit4 = (int) (21);
_i = (int) (0) ;
for (;_i <= limit4 ;_i = _i + step4 ) {
 //BA.debugLineNum = 116;BA.debugLine="Dim lbl As Label";
_lbl = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 117;BA.debugLine="lbl.Initialize(\"\")";
_lbl.Initialize(mostCurrent.activityBA,"");
 //BA.debugLineNum = 119;BA.debugLine="lbl.Text = (i + 1) & \". \" & FeatureNames(i)";
_lbl.setText(BA.ObjectToCharSequence(BA.NumberToString((_i+1))+". "+mostCurrent._featurenames[_i]));
 //BA.debugLineNum = 120;BA.debugLine="lbl.TextColor = Colors.RGB(20, 70, 120)";
_lbl.setTextColor(anywheresoftware.b4a.keywords.Common.Colors.RGB((int) (20),(int) (70),(int) (120)));
 //BA.debugLineNum = 121;BA.debugLine="lbl.TextSize = 17";
_lbl.setTextSize((float) (17));
 //BA.debugLineNum = 122;BA.debugLine="lbl.Typeface = Typeface.DEFAULT_BOLD";
_lbl.setTypeface(anywheresoftware.b4a.keywords.Common.Typeface.DEFAULT_BOLD);
 //BA.debugLineNum = 124;BA.debugLine="sv.Panel.AddView(lbl, 10dip, y, sv.Width - 20dip";
mostCurrent._sv.getPanel().AddView((android.view.View)(_lbl.getObject()),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10)),_y,(int) (mostCurrent._sv.getWidth()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (20))),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (35)));
 //BA.debugLineNum = 126;BA.debugLine="y = y + 35dip";
_y = (int) (_y+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (35)));
 //BA.debugLineNum = 129;BA.debugLine="Dim Options() As String";
_options = new String[(int) (0)];
java.util.Arrays.fill(_options,"");
 //BA.debugLineNum = 130;BA.debugLine="Options = Regex.Split(\",\", FeatureOptions(i))";
_options = anywheresoftware.b4a.keywords.Common.Regex.Split(",",mostCurrent._featureoptions[_i]);
 //BA.debugLineNum = 133;BA.debugLine="Dim FeaturePanel As Panel";
_featurepanel = new anywheresoftware.b4a.objects.PanelWrapper();
 //BA.debugLineNum = 134;BA.debugLine="FeaturePanel.Initialize(\"\")";
_featurepanel.Initialize(mostCurrent.activityBA,"");
 //BA.debugLineNum = 136;BA.debugLine="sv.Panel.AddView(FeaturePanel, 5dip, y, _";
mostCurrent._sv.getPanel().AddView((android.view.View)(_featurepanel.getObject()),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (5)),_y,(int) (mostCurrent._sv.getWidth()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10))),(int) (anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (38))*_options.length));
 //BA.debugLineNum = 140;BA.debugLine="For j = 0 To Options.Length - 1";
{
final int step18 = 1;
final int limit18 = (int) (_options.length-1);
_j = (int) (0) ;
for (;_j <= limit18 ;_j = _j + step18 ) {
 //BA.debugLineNum = 142;BA.debugLine="Dim Parts() As String";
_parts = new String[(int) (0)];
java.util.Arrays.fill(_parts,"");
 //BA.debugLineNum = 143;BA.debugLine="Parts = Regex.Split(\":\", Options(j))";
_parts = anywheresoftware.b4a.keywords.Common.Regex.Split(":",_options[_j]);
 //BA.debugLineNum = 145;BA.debugLine="Dim rb As RadioButton";
_rb = new anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper();
 //BA.debugLineNum = 146;BA.debugLine="rb.Initialize(\"rb\")";
_rb.Initialize(mostCurrent.activityBA,"rb");
 //BA.debugLineNum = 148;BA.debugLine="rb.Tag = i & \"|\" & Parts(0)";
_rb.setTag((Object)(BA.NumberToString(_i)+"|"+_parts[(int) (0)]));
 //BA.debugLineNum = 149;BA.debugLine="rb.Text = Parts(0) & \" - \" & Parts(1)";
_rb.setText(BA.ObjectToCharSequence(_parts[(int) (0)]+" - "+_parts[(int) (1)]));
 //BA.debugLineNum = 150;BA.debugLine="rb.TextSize = 14";
_rb.setTextSize((float) (14));
 //BA.debugLineNum = 152;BA.debugLine="If j = 0 Then";
if (_j==0) { 
 //BA.debugLineNum = 153;BA.debugLine="rb.Checked = True";
_rb.setChecked(anywheresoftware.b4a.keywords.Common.True);
 //BA.debugLineNum = 154;BA.debugLine="Selected(i) = Parts(0)";
mostCurrent._selected[_i] = _parts[(int) (0)];
 }else {
 //BA.debugLineNum = 156;BA.debugLine="rb.Checked = False";
_rb.setChecked(anywheresoftware.b4a.keywords.Common.False);
 };
 //BA.debugLineNum = 161;BA.debugLine="FeaturePanel.AddView(rb, 5dip, _";
_featurepanel.AddView((android.view.View)(_rb.getObject()),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (5)),(int) (_j*anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (38))),(int) (_featurepanel.getWidth()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10))),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (38)));
 }
};
 //BA.debugLineNum = 166;BA.debugLine="y = y + 38dip * Options.Length";
_y = (int) (_y+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (38))*_options.length);
 //BA.debugLineNum = 167;BA.debugLine="y = y + 12dip";
_y = (int) (_y+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (12)));
 }
};
 //BA.debugLineNum = 171;BA.debugLine="ContentHeight = y + 10dip";
_contentheight = (int) (_y+anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10)));
 //BA.debugLineNum = 172;BA.debugLine="sv.Panel.Height = ContentHeight";
mostCurrent._sv.getPanel().setHeight(_contentheight);
 //BA.debugLineNum = 175;BA.debugLine="lblResult.Initialize(\"\")";
mostCurrent._lblresult.Initialize(mostCurrent.activityBA,"");
 //BA.debugLineNum = 176;BA.debugLine="lblResult.Text = \"Select all 22 features\"";
mostCurrent._lblresult.setText(BA.ObjectToCharSequence("Select all 22 features"));
 //BA.debugLineNum = 177;BA.debugLine="lblResult.TextColor = Colors.Blue";
mostCurrent._lblresult.setTextColor(anywheresoftware.b4a.keywords.Common.Colors.Blue);
 //BA.debugLineNum = 178;BA.debugLine="lblResult.TextSize = 14";
mostCurrent._lblresult.setTextSize((float) (14));
 //BA.debugLineNum = 179;BA.debugLine="lblResult.Gravity = Gravity.CENTER";
mostCurrent._lblresult.setGravity(anywheresoftware.b4a.keywords.Common.Gravity.CENTER);
 //BA.debugLineNum = 181;BA.debugLine="Activity.AddView(lblResult, 5dip, _         Activ";
mostCurrent._activity.AddView((android.view.View)(mostCurrent._lblresult.getObject()),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (5)),(int) (mostCurrent._activity.getHeight()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (98))),(int) (mostCurrent._activity.getWidth()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10))),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (35)));
 //BA.debugLineNum = 185;BA.debugLine="btnPredict.Initialize(\"btnPredict\")";
mostCurrent._btnpredict.Initialize(mostCurrent.activityBA,"btnPredict");
 //BA.debugLineNum = 186;BA.debugLine="btnPredict.Text = \"PREDICT MUSHROOM CLASS\"";
mostCurrent._btnpredict.setText(BA.ObjectToCharSequence("PREDICT MUSHROOM CLASS"));
 //BA.debugLineNum = 187;BA.debugLine="btnPredict.TextSize = 16";
mostCurrent._btnpredict.setTextSize((float) (16));
 //BA.debugLineNum = 188;BA.debugLine="btnPredict.Color = Colors.RGB(25, 110, 75)";
mostCurrent._btnpredict.setColor(anywheresoftware.b4a.keywords.Common.Colors.RGB((int) (25),(int) (110),(int) (75)));
 //BA.debugLineNum = 189;BA.debugLine="btnPredict.TextColor = Colors.White";
mostCurrent._btnpredict.setTextColor(anywheresoftware.b4a.keywords.Common.Colors.White);
 //BA.debugLineNum = 191;BA.debugLine="Activity.AddView(btnPredict, 10dip, _         Act";
mostCurrent._activity.AddView((android.view.View)(mostCurrent._btnpredict.getObject()),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (10)),(int) (mostCurrent._activity.getHeight()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (55))),(int) (mostCurrent._activity.getWidth()-anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (20))),anywheresoftware.b4a.keywords.Common.DipToCurrent((int) (45)));
 //BA.debugLineNum = 194;BA.debugLine="End Sub";
return "";
}
public static String  _globals() throws Exception{
 //BA.debugLineNum = 12;BA.debugLine="Sub Globals";
 //BA.debugLineNum = 14;BA.debugLine="Private sv As ScrollView";
mostCurrent._sv = new anywheresoftware.b4a.objects.ScrollViewWrapper();
 //BA.debugLineNum = 15;BA.debugLine="Private btnPredict As Button";
mostCurrent._btnpredict = new anywheresoftware.b4a.objects.ButtonWrapper();
 //BA.debugLineNum = 16;BA.debugLine="Private lblResult As Label";
mostCurrent._lblresult = new anywheresoftware.b4a.objects.LabelWrapper();
 //BA.debugLineNum = 18;BA.debugLine="Private FeatureNames() As String";
mostCurrent._featurenames = new String[(int) (0)];
java.util.Arrays.fill(mostCurrent._featurenames,"");
 //BA.debugLineNum = 19;BA.debugLine="Private FeatureOptions() As String";
mostCurrent._featureoptions = new String[(int) (0)];
java.util.Arrays.fill(mostCurrent._featureoptions,"");
 //BA.debugLineNum = 20;BA.debugLine="Private Selected(22) As String";
mostCurrent._selected = new String[(int) (22)];
java.util.Arrays.fill(mostCurrent._selected,"");
 //BA.debugLineNum = 22;BA.debugLine="Private ContentHeight As Int";
_contentheight = 0;
 //BA.debugLineNum = 24;BA.debugLine="Private XGBLoaded As Boolean";
_xgbloaded = false;
 //BA.debugLineNum = 25;BA.debugLine="Private AdaLoaded As Boolean";
_adaloaded = false;
 //BA.debugLineNum = 26;BA.debugLine="Private ANNLoaded As Boolean";
_annloaded = false;
 //BA.debugLineNum = 27;BA.debugLine="Private RFLoaded As Boolean";
_rfloaded = false;
 //BA.debugLineNum = 28;BA.debugLine="Private SVMLoaded As Boolean";
_svmloaded = false;
 //BA.debugLineNum = 30;BA.debugLine="End Sub";
return "";
}
public static String  _initializefeatures() throws Exception{
 //BA.debugLineNum = 50;BA.debugLine="Sub InitializeFeatures";
 //BA.debugLineNum = 52;BA.debugLine="FeatureNames = Array As String( _         \"Cap Sh";
mostCurrent._featurenames = new String[]{"Cap Shape","Cap Surface","Cap Color","Bruises","Odor","Gill Attachment","Gill Spacing","Gill Size","Gill Color","Stalk Shape","Stalk Root","Stalk Surface Above Ring","Stalk Surface Below Ring","Stalk Color Above Ring","Stalk Color Below Ring","Veil Type","Veil Color","Ring Number","Ring Type","Spore Print Color","Population","Habitat"};
 //BA.debugLineNum = 76;BA.debugLine="FeatureOptions = Array As String( _         \"b:Be";
mostCurrent._featureoptions = new String[]{"b:Bell,c:Conical,x:Convex,f:Flat,k:Knobbed,s:Sunken","f:Fibrous,g:Grooves,y:Scaly,s:Smooth","n:Brown,b:Buff,c:Cinnamon,g:Gray,r:Green,p:Pink,u:Purple,e:Red,w:White,y:Yellow","t:Bruises,f:No Bruises","a:Almond,l:Anise,c:Creosote,y:Fishy,f:Foul,m:Musty,n:None,p:Pungent,s:Spicy","a:Attached,d:Descending,f:Free,n:Notched","c:Close,w:Crowded,d:Distant","b:Broad,n:Narrow","k:Black,n:Brown,b:Buff,h:Chocolate,g:Gray,r:Green,o:Orange,p:Pink,u:Purple,e:Red,w:White,y:Yellow","e:Enlarging,t:Tapering","b:Bulbous,c:Club,u:Cup,e:Equal,z:Rhizomorphs,r:Rooted,?:Missing","f:Fibrous,y:Scaly,k:Silky,s:Smooth","f:Fibrous,y:Scaly,k:Silky,s:Smooth","n:Brown,b:Buff,c:Cinnamon,g:Gray,o:Orange,p:Pink,e:Red,w:White,y:Yellow","n:Brown,b:Buff,c:Cinnamon,g:Gray,o:Orange,p:Pink,e:Red,w:White,y:Yellow","p:Partial,u:Universal","n:Brown,o:Orange,w:White,y:Yellow","n:None,o:One,t:Two","c:Cobwebby,e:Evanescent,f:Flaring,l:Large,n:None,p:Pendant,s:Sheathing,z:Zone","k:Black,n:Brown,b:Buff,h:Chocolate,r:Green,o:Orange,u:Purple,w:White,y:Yellow","a:Abundant,c:Clustered,n:Numerous,s:Scattered,v:Several,y:Solitary","g:Grasses,l:Leaves,m:Meadows,p:Paths,u:Urban,w:Waste,d:Woods"};
 //BA.debugLineNum = 100;BA.debugLine="End Sub";
return "";
}
public static String  _loadallmodels() throws Exception{
 //BA.debugLineNum = 416;BA.debugLine="Sub LoadAllModels";
 //BA.debugLineNum = 418;BA.debugLine="XGBLoaded = False";
_xgbloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 419;BA.debugLine="AdaLoaded = False";
_adaloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 420;BA.debugLine="ANNLoaded = False";
_annloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 421;BA.debugLine="RFLoaded = False";
_rfloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 422;BA.debugLine="SVMLoaded = False";
_svmloaded = anywheresoftware.b4a.keywords.Common.False;
 //BA.debugLineNum = 428;BA.debugLine="Try";
try { //BA.debugLineNum = 429;BA.debugLine="XGBoostModel.Initialize";
mostCurrent._xgboostmodel._initialize /*String*/ (mostCurrent.activityBA);
 //BA.debugLineNum = 430;BA.debugLine="XGBLoaded = XGBoostModel.LoadModel(\"xgboost_mush";
_xgbloaded = mostCurrent._xgboostmodel._loadmodel /*boolean*/ (mostCurrent.activityBA,"xgboost_mushroom.json");
 //BA.debugLineNum = 431;BA.debugLine="Log(\"XGBoost loaded: \" & XGBLoaded)";
anywheresoftware.b4a.keywords.Common.LogImpl("8458767","XGBoost loaded: "+BA.ObjectToString(_xgbloaded),0);
 } 
       catch (Exception e11) {
			processBA.setLastException(e11); //BA.debugLineNum = 434;BA.debugLine="Log(\"XGBoost loading error: \" & LastException.Me";
anywheresoftware.b4a.keywords.Common.LogImpl("8458770","XGBoost loading error: "+anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 //BA.debugLineNum = 441;BA.debugLine="Try";
try { //BA.debugLineNum = 442;BA.debugLine="AdaBoostModel.Initialize";
mostCurrent._adaboostmodel._initialize /*String*/ (mostCurrent.activityBA);
 //BA.debugLineNum = 443;BA.debugLine="AdaLoaded = AdaBoostModel.LoadModel(\"adaboost_mu";
_adaloaded = mostCurrent._adaboostmodel._loadmodel /*boolean*/ (mostCurrent.activityBA,"adaboost_mushroom.json");
 //BA.debugLineNum = 444;BA.debugLine="Log(\"AdaBoost loaded: \" & AdaLoaded)";
anywheresoftware.b4a.keywords.Common.LogImpl("8458780","AdaBoost loaded: "+BA.ObjectToString(_adaloaded),0);
 } 
       catch (Exception e18) {
			processBA.setLastException(e18); //BA.debugLineNum = 447;BA.debugLine="Log(\"AdaBoost loading error: \" & LastException.M";
anywheresoftware.b4a.keywords.Common.LogImpl("8458783","AdaBoost loading error: "+anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 //BA.debugLineNum = 454;BA.debugLine="Try";
try { //BA.debugLineNum = 455;BA.debugLine="ANNModel.Initialize";
mostCurrent._annmodel._initialize /*String*/ (mostCurrent.activityBA);
 //BA.debugLineNum = 456;BA.debugLine="ANNLoaded = ANNModel.LoadModel(\"ann_mushroom.jso";
_annloaded = mostCurrent._annmodel._loadmodel /*boolean*/ (mostCurrent.activityBA,"ann_mushroom.json");
 //BA.debugLineNum = 457;BA.debugLine="Log(\"ANN loaded: \" & ANNLoaded)";
anywheresoftware.b4a.keywords.Common.LogImpl("8458793","ANN loaded: "+BA.ObjectToString(_annloaded),0);
 } 
       catch (Exception e25) {
			processBA.setLastException(e25); //BA.debugLineNum = 460;BA.debugLine="Log(\"ANN loading error: \" & LastException.Messag";
anywheresoftware.b4a.keywords.Common.LogImpl("8458796","ANN loading error: "+anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 //BA.debugLineNum = 467;BA.debugLine="Try";
try { //BA.debugLineNum = 468;BA.debugLine="RFModel.LoadModel(File.DirAssets, \"rf_mushroom.j";
mostCurrent._rfmodel._loadmodel /*String*/ (mostCurrent.activityBA,anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"rf_mushroom.json");
 //BA.debugLineNum = 469;BA.debugLine="RFLoaded = True";
_rfloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 470;BA.debugLine="Log(\"Random Forest loaded\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8458806","Random Forest loaded",0);
 } 
       catch (Exception e32) {
			processBA.setLastException(e32); //BA.debugLineNum = 473;BA.debugLine="Log(\"RF loading error: \" & LastException.Message";
anywheresoftware.b4a.keywords.Common.LogImpl("8458809","RF loading error: "+anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 //BA.debugLineNum = 480;BA.debugLine="Try";
try { //BA.debugLineNum = 481;BA.debugLine="SVMModel.LoadModel(File.DirAssets, \"svm_mushroom";
mostCurrent._svmmodel._loadmodel /*String*/ (mostCurrent.activityBA,anywheresoftware.b4a.keywords.Common.File.getDirAssets(),"svm_mushroom.json");
 //BA.debugLineNum = 482;BA.debugLine="SVMLoaded = True";
_svmloaded = anywheresoftware.b4a.keywords.Common.True;
 //BA.debugLineNum = 483;BA.debugLine="Log(\"SVM loaded\")";
anywheresoftware.b4a.keywords.Common.LogImpl("8458819","SVM loaded",0);
 } 
       catch (Exception e39) {
			processBA.setLastException(e39); //BA.debugLineNum = 486;BA.debugLine="Log(\"SVM loading error: \" & LastException.Messag";
anywheresoftware.b4a.keywords.Common.LogImpl("8458822","SVM loading error: "+anywheresoftware.b4a.keywords.Common.LastException(mostCurrent.activityBA).getMessage(),0);
 };
 //BA.debugLineNum = 489;BA.debugLine="End Sub";
return "";
}

public static void initializeProcessGlobals() {
    
    if (main.processGlobalsRun == false) {
	    main.processGlobalsRun = true;
		try {
		        main._process_globals();
rfmodel._process_globals();
svmmodel._process_globals();
adaboostmodel._process_globals();
xgboostmodel._process_globals();
annmodel._process_globals();
		
        } catch (Exception e) {
			throw new RuntimeException(e);
		}
    }
}public static String  _process_globals() throws Exception{
 //BA.debugLineNum = 9;BA.debugLine="Sub Process_Globals";
 //BA.debugLineNum = 10;BA.debugLine="End Sub";
return "";
}
public static String  _rb_checkedchange(boolean _checked) throws Exception{
anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper _rb = null;
String _tagtext = "";
String[] _parts = null;
int _featureindex = 0;
String _featurevalue = "";
 //BA.debugLineNum = 200;BA.debugLine="Sub rb_CheckedChange(Checked As Boolean)";
 //BA.debugLineNum = 202;BA.debugLine="If Checked = False Then Return";
if (_checked==anywheresoftware.b4a.keywords.Common.False) { 
if (true) return "";};
 //BA.debugLineNum = 204;BA.debugLine="Dim rb As RadioButton = Sender";
_rb = new anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper();
_rb = (anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper) anywheresoftware.b4a.AbsObjectWrapper.ConvertToWrapper(new anywheresoftware.b4a.objects.CompoundButtonWrapper.RadioButtonWrapper(), (android.widget.RadioButton)(anywheresoftware.b4a.keywords.Common.Sender(mostCurrent.activityBA)));
 //BA.debugLineNum = 205;BA.debugLine="Dim TagText As String = rb.Tag";
_tagtext = BA.ObjectToString(_rb.getTag());
 //BA.debugLineNum = 207;BA.debugLine="Dim Parts() As String";
_parts = new String[(int) (0)];
java.util.Arrays.fill(_parts,"");
 //BA.debugLineNum = 208;BA.debugLine="Parts = Regex.Split(\"\\|\", TagText)";
_parts = anywheresoftware.b4a.keywords.Common.Regex.Split("\\|",_tagtext);
 //BA.debugLineNum = 210;BA.debugLine="Dim FeatureIndex As Int = Parts(0)";
_featureindex = (int)(Double.parseDouble(_parts[(int) (0)]));
 //BA.debugLineNum = 211;BA.debugLine="Dim FeatureValue As String = Parts(1)";
_featurevalue = _parts[(int) (1)];
 //BA.debugLineNum = 213;BA.debugLine="Selected(FeatureIndex) = FeatureValue";
mostCurrent._selected[_featureindex] = _featurevalue;
 //BA.debugLineNum = 215;BA.debugLine="End Sub";
return "";
}
}
