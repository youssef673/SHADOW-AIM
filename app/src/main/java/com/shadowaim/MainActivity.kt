package com.shadowaim
import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
class MainActivity:AppCompatActivity(){
 private val captureRequest=4102
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContentView(R.layout.activity_main)
 val status=findViewById<TextView>(R.id.status)
 findViewById<Button>(R.id.startCapture).setOnClickListener{val mgr=getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager;startActivityForResult(mgr.createScreenCaptureIntent(),captureRequest)}
 findViewById<Button>(R.id.stopCapture).setOnClickListener{stopService(Intent(this,CaptureService::class.java));status.text="Acquisizione interrotta."}
 findViewById<Button>(R.id.overlay).setOnClickListener{if(!Settings.canDrawOverlays(this))startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:$packageName"))) else startService(Intent(this,TrainingOverlayService::class.java))}
 }
 @Deprecated("MediaProjection consent callback")
 override fun onActivityResult(requestCode:Int,resultCode:Int,data:Intent?){super.onActivityResult(requestCode,resultCode,data);if(requestCode==captureRequest&&resultCode==Activity.RESULT_OK&&data!=null){val i=Intent(this,CaptureService::class.java).putExtra(CaptureService.CODE,resultCode).putExtra(CaptureService.DATA,data);ContextCompat.startForegroundService(this,i);findViewById<TextView>(R.id.status).text="Acquisizione attiva; elaborazione locale."}else if(requestCode==captureRequest)findViewById<TextView>(R.id.status).text="Consenso non concesso."}
}