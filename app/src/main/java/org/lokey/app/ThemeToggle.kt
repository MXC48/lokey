package org.lokey.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

@android.annotation.SuppressLint("ViewConstructor")
class ThemeToggle(context:Context,private val light:Boolean,private val toggle:()->Unit):View(context) {
    private val paint=Paint(Paint.ANTI_ALIAS_FLAG).apply { strokeWidth=dp(1.6f);strokeCap=Paint.Cap.ROUND;strokeJoin=Paint.Join.ROUND }
    private val moon=Path().apply {
        moveTo(dp(6f),dp(4f))
        cubicTo(-dp(2f),dp(6f),-dp(6f),-dp(2f),-dp(1f),-dp(7f))
        cubicTo(-dp(10f),-dp(6f),-dp(11f),dp(7f),-dp(2f),dp(9f))
        cubicTo(dp(2f),dp(10f),dp(5f),dp(7f),dp(6f),dp(4f))
    }
    private fun dp(value:Float)=value*resources.displayMetrics.density
    init {
        contentDescription=if(light) context.tr("Switch to dark theme") else context.tr("Switch to light theme")
        isClickable=true;isFocusable=true;isSoundEffectsEnabled=false
        setOnClickListener { toggle() }
    }
    override fun onDraw(canvas:Canvas) {
        val x=width/2f;val y=height/2f
        paint.color=if(light) Color.rgb(227,227,222) else Color.rgb(42,43,45);paint.style=Paint.Style.FILL
        canvas.drawRoundRect(0f,0f,width.toFloat(),height.toFloat(),dp(14f),dp(14f),paint)
        paint.color=if(light) Color.rgb(38,39,40) else Color.rgb(245,240,231);paint.style=Paint.Style.STROKE
        if(!light) {
            canvas.drawCircle(x,y,dp(4f),paint)
            for(i in 0..7) {
                val angle=i*Math.PI/4
                canvas.drawLine(x+cos(angle).toFloat()*dp(7f),y+sin(angle).toFloat()*dp(7f),x+cos(angle).toFloat()*dp(9f),y+sin(angle).toFloat()*dp(9f),paint)
            }
        } else {
            canvas.save()
            canvas.translate(x,y)
            canvas.drawPath(moon,paint)
            canvas.restore()
        }
    }
}
