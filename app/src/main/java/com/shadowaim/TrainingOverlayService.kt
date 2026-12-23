package com.shadowaim
import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView
class TrainingOverlayService:Service(){
 private var panel:TextView?=null
 override fun onCreate(){super.onCreate();val wm=getSystemService(WINDOW_SERVICE) as WindowManager;val type=if(Build.VERSION.SDK_INT>=26)WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
 val p=WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT,WindowManager.LayoutParams.WRAP_CONTENT,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,PixelFormat.TRANSLUCENT).apply{gravity=Gravity.TOP or Gravity.END;x=16;y=150}
 panel=TextView(this).apply{text="SHADOW AIM\nPannello allenamento";setTextColor(-1);setBackgroundColor(0xCC102B3B.toInt());setPadding(18,14,18,14)};wm.addView(panel,p)}
 override fun onDestroy(){panel?.let{(getSystemService(WINDOW_SERVICE) as WindowManager).removeView(it)};super.onDestroy()}
 override fun onBind(intent:Intent?):IBinder?=null
}