package pl.mbot.bridge;
import android.accessibilityservice.*;
import android.view.accessibility.*;
import android.graphics.Path;
import android.view.WindowManager;
import android.graphics.Point;
public class TouchService extends AccessibilityService {
 static volatile TouchService instance;
 static final String TARGET="com.inmotion.sweeprobot.mbot";
 @Override protected void onServiceConnected(){instance=this;}
 @Override public void onAccessibilityEvent(AccessibilityEvent e){}
 @Override public void onInterrupt(){}
 @Override public void onDestroy(){instance=null;super.onDestroy();}
 boolean allowed(){ AccessibilityNodeInfo n=getRootInActiveWindow(); if(n==null)return false; try{return TARGET.contentEquals(n.getPackageName());}finally{n.recycle();} }
 boolean gesture(float x,float y,float a,float b,int ms){if(!allowed())return false; Point s=new Point(); getSystemService(WindowManager.class).getDefaultDisplay().getRealSize(s); Path p=new Path();p.moveTo(x*s.x,y*s.y);p.lineTo(a*s.x,b*s.y);return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(p,0,ms)).build(),null,null);}
}
