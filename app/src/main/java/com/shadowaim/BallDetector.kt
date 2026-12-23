package com.shadowaim
import android.graphics.Bitmap
import org.opencv.android.Utils
import org.opencv.core.*
import org.opencv.imgproc.Imgproc
data class BallCandidate(val x:Float,val y:Float,val radius:Float)
object BallDetector{
 init{try{System.loadLibrary("opencv_java4")}catch(_:UnsatisfiedLinkError){}}
 fun detect(bitmap:Bitmap):List<BallCandidate>{val src=Mat();val gray=Mat();val circles=Mat();return try{Utils.bitmapToMat(bitmap,src);Imgproc.cvtColor(src,gray,Imgproc.COLOR_RGBA2GRAY);Imgproc.GaussianBlur(gray,gray,Size(9.0,9.0),2.0);Imgproc.HoughCircles(gray,circles,Imgproc.HOUGH_GRADIENT,1.4,22.0,110.0,25.0,7,42);(0 until circles.cols()).mapNotNull{i->val v=circles.get(0,i)?:return@mapNotNull null;if(v.size<3)null else BallCandidate(v[0].toFloat(),v[1].toFloat(),v[2].toFloat())}}catch(_:Exception){emptyList()}finally{src.release();gray.release();circles.release()}}
}