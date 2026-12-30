package org.lokey.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.view.View

@android.annotation.SuppressLint("ViewConstructor")
class UploadPreview(context:Context,color:Int,upload:()->Unit):View(context) {
    private val pen=Paint(Paint.ANTI_ALIAS_FLAG).apply {
        this.color=color;strokeWidth=1.5f;style=Paint.Style.STROKE;strokeCap=Paint.Cap.ROUND;strokeJoin=Paint.Join.ROUND
    }
    private val arrow=Path().apply {
        moveTo(0f,8f);lineTo(0f,-15f)
        moveTo(-8f,-7f);lineTo(0f,-15f);lineTo(8f,-7f)
        moveTo(-17f,5f);lineTo(-17f,17f);lineTo(17f,17f);lineTo(17f,5f)
    }
    init {
        contentDescription=context.tr("Upload your image");isClickable=true;isFocusable=true
        setOnClickListener { upload() }
    }
    override fun onMeasure(widthMeasureSpec:Int,heightMeasureSpec:Int) {
        val width=MeasureSpec.getSize(widthMeasureSpec)
        setMeasuredDimension(width,PresetPreview.thumbnailHeight(width))
    }
    override fun onDraw(canvas:Canvas) {
        val unit=height/80f
        canvas.save()
        canvas.translate(width/2f,height/2f)
        canvas.scale(unit,unit)
        canvas.drawPath(arrow,pen)
        canvas.restore()
    }
}
