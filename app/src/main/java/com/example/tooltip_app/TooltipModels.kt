package com.example.tooltip_app

data class TooltipResponse(
    val campaign_type: String,
    val details: Details,
    val display_trigger: Boolean,
    val id: String,
    val screen: String,
    val trigger_event: String
)

data class Details(
    val tooltips: List<Tooltip>
)

data class Tooltip(
    val _id: String,
    val clickAction: String,
    val ctaText: String,
    val enableBackdrop: Boolean,
    val eventName: String,
    val link: String?,
    val order: Int,
    val position: String?,
    val arrowPosition: String? = null,
    val styling: Styling,
    val subtitleText: String,
    val target: String,
    val titleText: String,
    val url: String?
)

data class Styling(
    val appearance: Appearance,
    val cta: Cta,
    val subTitle: TextStyle,
    val title: TextStyle
)

data class Appearance(
    val arrowStyle: ArrowStyle,
    val backdropOpacity: Int,
    val colors: Colors,
    val cornerRadius: CornerRadius,
    val highlight: Highlight,
    val padding: Padding,
    val width: Int?
)

data class ArrowStyle(
    val height: Int,
    val width: Int
)

data class Colors(
    val arrow: String,
    val backdrop: String,
    val tooltip: String
)

data class CornerRadius(
    val bottomLeft: Int,
    val bottomRight: Int,
    val topLeft: Int,
    val topRight: Int
)

data class Highlight(
    val padding: Int,
    val radius: Int
)

data class Padding(
    val bottom: Int,
    val left: Int,
    val right: Int,
    val top: Int
)

data class Cta(
    val container: Container,
    val cornerRadius: CornerRadius,
    val margin: Margin,
    val text: TextStyle
)

data class Container(
    val alignment: String,
    val backgroundColor: String,
    val borderColor: String,
    val borderWidth: Int,
    val ctaFullWidth: Boolean,
    val ctaWidth: Int,
    val height: Int
)

data class Margin(
    val bottom: Int,
    val left: Int,
    val right: Int,
    val top: Int
)

data class TextStyle(
    val color: String,
    val fontFamily: String,
    val fontSize: Int,
    val margin: Margin,
    val textAlign: String
)