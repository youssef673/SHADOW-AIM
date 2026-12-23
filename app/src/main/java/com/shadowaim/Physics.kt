package com.shadowaim
import kotlin.math.hypot
data class V2(val x:Double,val y:Double){operator fun plus(b:V2)=V2(x+b.x,y+b.y);operator fun minus(b:V2)=V2(x-b.x,y-b.y);operator fun times(k:Double)=V2(x*k,y*k);fun dot(b:V2)=x*b.x+y*b.y;fun len()=hypot(x,y)}
data class Ball(var p:V2,var v:V2,val r:Double,val id:Int)
data class Bounds(val l:Double,val t:Double,val r:Double,val b:Double)
data class Simulation(val paths:Map<Int,List<V2>>)
object Physics{
 fun simulate(source:List<Ball>,box:Bounds,steps:Int=600,dt:Double=1.0/60):Simulation{val balls=source.map{it.copy()}.toMutableList();val paths=balls.associate{it.id to mutableListOf(it.p)}.toMutableMap()
 repeat(steps){balls.forEach{a->a.p=a.p+a.v*dt
 if(a.p.x-a.r<box.l||a.p.x+a.r>box.r){a.p=V2(a.p.x.coerceIn(box.l+a.r,box.r-a.r),a.p.y);a.v=V2(-a.v.x*.88,a.v.y)}
 if(a.p.y-a.r<box.t||a.p.y+a.r>box.b){a.p=V2(a.p.x,a.p.y.coerceIn(box.t+a.r,box.b-a.r));a.v=V2(a.v.x,-a.v.y*.88)}
 a.v=a.v*.992;if(a.v.len()<1.0)a.v=V2(0.0,0.0);paths[a.id]?.add(a.p)}
 for(i in balls.indices)for(j in i+1 until balls.size){val a=balls[i];val b=balls[j];val dv=b.p-a.p;val d=dv.len();val min=a.r+b.r;if(d>.001&&d<min){val n=dv*(1/d);val rel=(a.v-b.v).dot(n);if(rel>0){a.v=a.v-n*rel;b.v=b.v+n*rel};val overlap=min-d;a.p=a.p-n*(overlap/2);b.p=b.p+n*(overlap/2)}}}
 return Simulation(paths)}
}