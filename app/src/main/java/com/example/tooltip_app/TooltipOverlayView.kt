package com.example.tooltip_app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.util.AttributeSet
import android.widget.FrameLayout
import kotlin.math.min
import androidx.core.graphics.toColorInt

class TooltipOverlayView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : FrameLayout(context, attrs, defStyleAttr) {

    private val backdropPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = "#99000000".toColorInt()
    }

    private val clearPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.TRANSPARENT
        xfermode = android.graphics.PorterDuffXfermode(android.graphics.PorterDuff.Mode.CLEAR)
    }

    private val highlightRect = RectF()
    private val tooltipRect = RectF()
    private val arrowPath = Path()
    private val tooltipPath = Path()

    init {
        setWillNotDraw(false)
    }

    var backdropColor: Int = "#000000".toColorInt()
        set(value) {
            field = value
            invalidate()
        }

    var backdropOpacity: Int = 70
        set(value) {
            field = value.coerceIn(0, 100)
            invalidate()
        }

    var highlightPadding: Float = 8f
        set(value) {
            field = value
            invalidate()
        }

    var highlightRadius: Float = 24f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipColor: Int = Color.BLUE
        set(value) {
            field = value
            invalidate()
        }

    var arrowColor: Int = "#fe6b35".toColorInt()
        set(value) {
            field = value
            invalidate()
        }

    var arrowWidth: Float = 18f
        set(value) {
            field = value
            invalidate()
        }

    var arrowHeight: Float = 24f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipWidth: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipHeight: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipCornerRadius: Float = 32f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipCornerRadii: FloatArray? = null
        set(value) {
            field = value
            invalidate()
        }

    var tooltipX: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var tooltipY: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var highlightX: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var highlightY: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var highlightWidth: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    var highlightHeight: Float = 0f
        set(value) {
            field = value
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        canvas.drawColor(Color.TRANSPARENT)
        backdropPaint.color = Color.argb(
            (backdropOpacity / 100f * 255).toInt(),
            Color.red(backdropColor),
            Color.green(backdropColor),
            Color.blue(backdropColor)
        )
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), backdropPaint)

        if (highlightWidth > 0f && highlightHeight > 0f) {
            highlightRect.set(
                highlightX - highlightPadding,
                highlightY - highlightPadding,
                highlightX + highlightWidth + highlightPadding,
                highlightY + highlightHeight + highlightPadding
            )
            canvas.drawRoundRect(highlightRect, highlightRadius, highlightRadius, clearPaint)
        }

        if (tooltipWidth > 0f && tooltipHeight > 0f) {
            val tooltipRectPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = tooltipColor
            }
            tooltipRect.set(tooltipX, tooltipY, tooltipX + tooltipWidth, tooltipY + tooltipHeight)
            tooltipPath.reset()
            val radii = tooltipCornerRadii
            if (radii != null && radii.size == 8) {
                tooltipPath.addRoundRect(tooltipRect, radii, Path.Direction.CW)
            } else {
                tooltipPath.addRoundRect(tooltipRect, tooltipCornerRadius, tooltipCornerRadius, Path.Direction.CW)
            }
            canvas.drawPath(tooltipPath, tooltipRectPaint)

            arrowPath.reset()
            val centerX = highlightX + (highlightWidth / 2f)
            val arrowBaseY = tooltipY
            val arrowTipY = tooltipY - arrowHeight
            arrowPath.moveTo(centerX, arrowTipY)
            arrowPath.lineTo(centerX - arrowWidth, arrowBaseY)
            arrowPath.lineTo(centerX + arrowWidth, arrowBaseY)
            arrowPath.close()
            canvas.drawPath(arrowPath, Paint(Paint.ANTI_ALIAS_FLAG).apply { color = arrowColor })
        }
    }
}