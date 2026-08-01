package com.example.tooltip_app

import android.app.Activity
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import com.example.tooltip_app.databinding.ActivityMainBinding
import androidx.core.graphics.toColorInt

class TooltipManager(
    private val activity: Activity,
    private val binding: ActivityMainBinding,
    tooltips: List<Tooltip>
) {
    private val tooltipList = tooltips.sortedBy { it.order }
    private val rootView by lazy { activity.findViewById<ViewGroup>(android.R.id.content) }
    private val overlayView = TooltipOverlayView(activity)

    private var currentIndex = 0

    fun start() {
        if (tooltipList.isEmpty()) {
            return
        }
        currentIndex = 0
        showCurrentTooltip()
    }

    private fun showCurrentTooltip() {
        if (currentIndex !in tooltipList.indices) {
            dismiss()
            return
        }

        val tooltip = tooltipList[currentIndex]
        val targetView = getTargetView(tooltip.target)

        if (overlayView.parent == null) {
            rootView.addView(
                overlayView,
                FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
            )
        }

        targetView.post {
            if (!ViewCompat.isAttachedToWindow(targetView)) {
                dismiss()
                return@post
            }
            renderTooltip(targetView, tooltip)
        }
    }

    private fun renderTooltip(targetView: View, tooltip: Tooltip) {
        val highlightPadding = tooltip.styling.appearance.highlight.padding.dpToPx(activity).toFloat()
        val highlightRadius = tooltip.styling.appearance.highlight.radius.dpToPx(activity).toFloat()
        val arrowHeight = tooltip.styling.appearance.arrowStyle.height.dpToPx(activity).toFloat()
        val arrowWidth = tooltip.styling.appearance.arrowStyle.width.dpToPx(activity).toFloat()

        overlayView.highlightPadding = highlightPadding
        overlayView.highlightRadius = highlightRadius
        overlayView.backdropOpacity = tooltip.styling.appearance.backdropOpacity
        overlayView.backdropColor = tooltip.styling.appearance.colors.backdrop.toColorInt()
        overlayView.tooltipColor = tooltip.styling.appearance.colors.tooltip.toColorInt()
        overlayView.tooltipCornerRadii = tooltip.styling.appearance.cornerRadius.toCornerRadii(activity)
        overlayView.arrowColor = tooltip.styling.appearance.colors.arrow.toColorInt()
        overlayView.arrowWidth = arrowWidth
        overlayView.arrowHeight = arrowHeight

        val content = TooltipCardFactory.create(activity, tooltip) {
            when (tooltip.clickAction.lowercase()) {
                "nextstep" -> next()
                else -> dismiss()
            }
        }

        val tooltipMaxWidth = tooltip.styling.appearance.width?.dpToPx(activity)
            ?: (rootView.width - (32.dpToPx(activity) * 2))
        val tooltipWidth = minOf(tooltipMaxWidth.toFloat(), rootView.width * 0.82f)

        content.measure(
            View.MeasureSpec.makeMeasureSpec(tooltipWidth.toInt(), View.MeasureSpec.AT_MOST),
            View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
        )

        val measuredWidth = maxOf(content.measuredWidth.toFloat(), tooltipWidth)
        val measuredHeight = content.measuredHeight.toFloat()

        val metrics = TooltipLayoutCalculator.calculate(
            activity = activity,
            rootView = rootView,
            targetView = targetView,
            tooltip = tooltip,
            arrowHeightPx = arrowHeight,
            horizontalMarginPx = 24.dpToPx(activity),
            verticalMarginPx = 24.dpToPx(activity)
        )

        overlayView.tooltipWidth = measuredWidth
        overlayView.tooltipHeight = measuredHeight
        overlayView.tooltipX = metrics.tooltipX
        overlayView.tooltipY = metrics.tooltipY
        overlayView.highlightX = metrics.targetX
        overlayView.highlightY = metrics.targetY
        overlayView.highlightWidth = metrics.targetWidth
        overlayView.highlightHeight = metrics.targetHeight

        overlayView.removeAllViews()
        overlayView.addView(
            content,
            FrameLayout.LayoutParams(
                measuredWidth.toInt(),
                measuredHeight.toInt()
            ).apply {
                leftMargin = metrics.tooltipX.toInt()
                topMargin = metrics.tooltipY.toInt()
            }
        )
    }

    fun next() {
        currentIndex++
        if (currentIndex >= tooltipList.size) {
            dismiss()
        } else {
            overlayView.removeAllViews()
            showCurrentTooltip()
        }
    }

    fun dismiss() {
        if (overlayView.parent === rootView) {
            rootView.removeView(overlayView)
        }
        currentIndex = 0
    }

    private fun getTargetView(target: String): View {
        return when (target) {
            "feedback_input" -> binding.feedbackInput
            "dropdown" -> binding.dropdown
            "seekBar" -> binding.seekBar
            "eventButton" -> binding.eventButton
            "secondPage" -> binding.secondPage
            else -> binding.feedbackInput
        }
    }

    private fun Int.dpToPx(activity: Activity): Int =
        (this * activity.resources.displayMetrics.density).toInt()

    private fun CornerRadius.toCornerRadii(activity: Activity): FloatArray {
        return floatArrayOf(
            topLeft.dpToPx(activity).toFloat(), topLeft.dpToPx(activity).toFloat(),
            topRight.dpToPx(activity).toFloat(), topRight.dpToPx(activity).toFloat(),
            bottomRight.dpToPx(activity).toFloat(), bottomRight.dpToPx(activity).toFloat(),
            bottomLeft.dpToPx(activity).toFloat(), bottomLeft.dpToPx(activity).toFloat()
        )
    }
}