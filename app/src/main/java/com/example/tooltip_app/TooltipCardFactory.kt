package com.example.tooltip_app

import android.app.Activity
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.graphics.toColorInt

object TooltipCardFactory {
    fun create(
        activity: Activity,
        tooltip: Tooltip,
        onCtaClick: () -> Unit
    ): LinearLayout {
        return LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(
                tooltip.styling.appearance.padding.left.dpToPx(activity),
                tooltip.styling.appearance.padding.top.dpToPx(activity),
                tooltip.styling.appearance.padding.right.dpToPx(activity),
                tooltip.styling.appearance.padding.bottom.dpToPx(activity)
            )
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            tooltip.styling.cta.container.alignment.toGravity().let { gravity = it }

            addView(createTitleView(activity, tooltip))
            addView(createSubtitleView(activity, tooltip))
            addView(createCtaView(activity, tooltip, onCtaClick))
        }
    }

    private fun createTitleView(activity: Activity, tooltip: Tooltip): TextView {
        return TextView(activity).apply {
            text = tooltip.titleText
            setTextColor(tooltip.styling.title.color.toColorInt())
            textSize = tooltip.styling.title.fontSize.toFloat()
            gravity = tooltip.styling.title.textAlign.toGravity()
            typeface = tooltip.styling.title.fontFamily.toTypeface()
            setPadding(
                tooltip.styling.title.margin.left.dpToPx(activity),
                tooltip.styling.title.margin.top.dpToPx(activity),
                tooltip.styling.title.margin.right.dpToPx(activity),
                tooltip.styling.title.margin.bottom.dpToPx(activity)
            )
        }
    }

    private fun createSubtitleView(activity: Activity, tooltip: Tooltip): TextView {
        return TextView(activity).apply {
            text = tooltip.subtitleText
            setTextColor(tooltip.styling.subTitle.color.toColorInt())
            textSize = tooltip.styling.subTitle.fontSize.toFloat()
            gravity = tooltip.styling.subTitle.textAlign.toGravity()
            typeface = tooltip.styling.subTitle.fontFamily.toTypeface()
            setPadding(
                tooltip.styling.subTitle.margin.left.dpToPx(activity),
                tooltip.styling.subTitle.margin.top.dpToPx(activity),
                tooltip.styling.subTitle.margin.right.dpToPx(activity),
                tooltip.styling.subTitle.margin.bottom.dpToPx(activity)
            )
        }
    }

    private fun createCtaView(
        activity: Activity,
        tooltip: Tooltip,
        onCtaClick: () -> Unit
    ): Button {
        return Button(activity).apply {
            text = tooltip.ctaText
            setTextColor(tooltip.styling.cta.text.color.toColorInt())
            textSize = tooltip.styling.cta.text.fontSize.toFloat()
            typeface = tooltip.styling.cta.text.fontFamily.toTypeface()
            setOnClickListener { onCtaClick() }

            val backgroundDrawable = GradientDrawable().apply {
                setColor(tooltip.styling.cta.container.backgroundColor.toColorInt())
                setStroke(
                    tooltip.styling.cta.container.borderWidth.dpToPx(activity),
                    tooltip.styling.cta.container.borderColor.toColorInt()
                )
                cornerRadii = tooltip.styling.cta.cornerRadius.toCornerRadii(activity)
            }
            background = backgroundDrawable

            val width = if (tooltip.styling.cta.container.ctaFullWidth) {
                ViewGroup.LayoutParams.MATCH_PARENT
            } else {
                tooltip.styling.cta.container.ctaWidth.dpToPx(activity)
            }
            val height = tooltip.styling.cta.container.height.dpToPx(activity)
            layoutParams = LinearLayout.LayoutParams(width, height).apply {
                gravity = tooltip.styling.cta.container.alignment.toGravity()
                setMargins(
                    tooltip.styling.cta.margin.left.dpToPx(activity),
                    tooltip.styling.cta.margin.top.dpToPx(activity),
                    tooltip.styling.cta.margin.right.dpToPx(activity),
                    tooltip.styling.cta.margin.bottom.dpToPx(activity)
                )
            }
        }
    }

    private fun String.toGravity(): Int {
        return when (lowercase()) {
            "right" -> Gravity.END
            "center" -> Gravity.CENTER_HORIZONTAL
            else -> Gravity.START
        }
    }

    private fun String.toTypeface(): Typeface {
        return when {
            lowercase().contains("bold") -> Typeface.DEFAULT_BOLD
            lowercase().contains("italic") -> Typeface.create(Typeface.DEFAULT, Typeface.ITALIC)
            else -> Typeface.DEFAULT
        }
    }

    private fun CornerRadius.toCornerRadii(activity: Activity): FloatArray {
        return floatArrayOf(
            topLeft.dpToPx(activity).toFloat(), topLeft.dpToPx(activity).toFloat(),
            topRight.dpToPx(activity).toFloat(), topRight.dpToPx(activity).toFloat(),
            bottomRight.dpToPx(activity).toFloat(), bottomRight.dpToPx(activity).toFloat(),
            bottomLeft.dpToPx(activity).toFloat(), bottomLeft.dpToPx(activity).toFloat()
        )
    }

    private fun Int.dpToPx(activity: Activity): Int =
        (this * activity.resources.displayMetrics.density).toInt()
}