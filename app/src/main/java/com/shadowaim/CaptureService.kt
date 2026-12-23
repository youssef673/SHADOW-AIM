package com.shadowaim
import android.app.*
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.PixelFormat
import android.hardware.display.DisplayManager
import android.hardware.display.VirtualDisplay
import android.media.ImageReader
import android.media.projection.MediaProjection
import android.media.projection.MediaProjectionManager
import android.os.Build
import android.os.IBinder
import android.util.DisplayMetrics
import android.view.WindowManager
import androidx.core.app.NotificationCompat

class CaptureService:Service(){
 companion object{const val CODE="resultCode";const val DATA="projectionData";const val CHANNEL="shadow_capture"}
 private var projection:MediaProjection?=null
 private var display:VirtualDisplay?=null
 private var reader:ImageReader?=null
 private var last=0L
 override fun onStartCommand(intent:Intent?,flags:Int,startId:Int):Int{
  channel()
  startForeground(7,NotificationCompat.Builder(this,CHANNEL).setContentTitle("SHADOW AIM — cattura attiva").setContentText("Analisi locale. Interrompi dall'app.").setSmallIcon(android.R.drawable.ic_menu_view).setOngoing(true).build())
  val data=intent?.getParcelableExtra<Intent>(DATA)?:return START_NOT_STICKY
  val mgr=getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
  projection=mgr.getMediaProjection(intent.getIntExtra(CODE,0),data)
  projection?.registerCallback(object:MediaProjection.Callback(){override fun onStop(){stopSelf()}},null)
  val dm=DisplayMetrics()
  @Suppress("DEPRECATION")
  val wm=getSystemService(WINDOW_SERVICE) as WindowManager
  @Suppress("DEPRECATION")
  wm.defaultDisplay.getRealMetrics(dm)
  reader=ImageReader.newInstance(dm.widthPixels,dm.heightPixels,PixelFormat.RGBA_8888,2)
  reader?.setOnImageAvailableListener({r->
   val image=r.acquireLatestImage()?:return@setOnImageAvailableListener
   if(System.currentTimeMillis()-last>400){
    last=System.currentTimeMillis()
    val bmp=Bitmap.createBitmap(image.width,image.height,Bitmap.Config.ARGB_8888)
    bmp.copyPixelsFromBuffer(image.planes[0].buffer)
    val found=BallDetector.detect(bmp)
    android.util.Log.d("ShadowAim","Circle candidates: "+found.size)
    bmp.recycle()
   }
   image.close()
  },null)
  display=projection?.createVirtualDisplay("ShadowAim",dm.widthPixels,dm.heightPixels,dm.densityDpi,DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,reader?.surface,null,null)
  return START_NOT_STICKY
 }
 private fun channel(){if(Build.VERSION.SDK_INT>=26){val c=NotificationChannel(CHANNEL,"SHADOW AIM capture",NotificationManager.IMPORTANCE_LOW);getSystemService(NotificationManager::class.java).createNotificationChannel(c)}}
 override fun onDestroy(){display?.release();reader?.close();projection?.stop();super.onDestroy()}
 override fun onBind(intent:Intent?):IBinder?=null
}