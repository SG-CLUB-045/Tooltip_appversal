package com.example.tooltip_app

import android.app.Activity
import android.view.View
import android.view.ViewGroup

data class TooltipLayoutMetrics(
    val targetX: Float,
    val targetY: Float,
    val targetWidth: Float,
    val targetHeight: Float,
    val tooltipX: Float,
    val tooltipY: Float,
    val tooltipWidth: Float,
    val tooltipHeight: Float
)

object TooltipLayoutCalculator {
    fun calculate(
        activity: Activity,
        rootView: ViewGroup,
        targetView: View,
        tooltip: Tooltip,
        arrowHeightPx: Float,
        horizontalMarginPx: Int,
        verticalMarginPx: Int
    ): TooltipLayoutMetrics {
        val location = IntArray(2)
        targetView.getLocationOnScreen(location)

        val rootLocation = IntArray(2)
        rootView.getLocationOnScreen(rootLocation)

        val targetX = (location[0] - rootLocation[0]).toFloat()
        val targetY = (location[1] - rootLocation[1]).toFloat()
        val targetWidth = targetView.width.toFloat()
        val targetHeight = targetView.height.toFloat()

        val tooltipMaxWidth = tooltip.styling.appearance.width?.dpToPx(activity)
            ?: (rootView.width - (horizontalMarginPx * 2))
        val tooltipWidth = minOf(tooltipMaxWidth.toFloat(), rootView.width * 0.82f)

        val contentPaddingTop = tooltip.styling.appearance.padding.top.dpToPx(activity)
        val contentPaddingBottom = tooltip.styling.appearance.padding.bottom.dpToPx(activity)

        val estimatedHeight = contentPaddingTop + contentPaddingBottom + 50.dpToPx(activity)
        val tooltipHeight = estimatedHeight.toFloat()

        val tooltipX = (targetX + (targetWidth / 2f) - (tooltipWidth / 2f)).coerceIn(
            horizontalMarginPx.toFloat(),
            (rootView.width - tooltipWidth - horizontalMarginPx)
        )

        val tooltipY = (targetY + targetHeight + contentPaddingTop + arrowHeightPx).coerceAtMost(
            (rootView.height - tooltipHeight - verticalMarginPx)
        )

        return TooltipLayoutMetrics(
            targetX = targetX,
            targetY = targetY,
            targetWidth = targetWidth,
            targetHeight = targetHeight,
            tooltipX = tooltipX,
            tooltipY = tooltipY,
            tooltipWidth = tooltipWidth,
            tooltipHeight = tooltipHeight
        )
    }

    private fun Int.dpToPx(activity: Activity): Int =
        (this * activity.resources.displayMetrics.density).toInt()
}