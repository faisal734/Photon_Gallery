package com.inferno.gallery.ui.editor.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.inferno.gallery.R
import kotlin.math.abs

/**
 * 13 granular image adjustment controls in standard order,
 * ranges, defaults, icons, and descriptions.
 */
enum class AdjustTool(
    @param:StringRes val labelRes: Int,
    val minValue: Float,
    val maxValue: Float,
    val defaultValue: Float,
    @param:DrawableRes val iconRes: Int,
    @param:StringRes val descriptionRes: Int
) {
    BRIGHTNESS(
        labelRes = R.string.editor_adjust_brightness,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_light_mode,
        descriptionRes = R.string.editor_adjust_brightness_desc
    ),
    CONTRAST(
        labelRes = R.string.editor_adjust_contrast,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_contrast,
        descriptionRes = R.string.editor_adjust_contrast_desc
    ),
    TONE(
        labelRes = R.string.editor_adjust_tone,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_auto_fix_high,
        descriptionRes = R.string.editor_adjust_tone_desc
    ),
    WHITE_POINT(
        labelRes = R.string.editor_adjust_white_point,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_circle,
        descriptionRes = R.string.editor_adjust_white_point_desc
    ),
    HIGHLIGHTS(
        labelRes = R.string.editor_adjust_highlights,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_brightness_medium,
        descriptionRes = R.string.editor_adjust_highlights_desc
    ),
    SHADOWS(
        labelRes = R.string.editor_adjust_shadows,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_brightness_low,
        descriptionRes = R.string.editor_adjust_shadows_desc
    ),
    BLACK_POINT(
        labelRes = R.string.editor_adjust_black_point,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_circle,
        descriptionRes = R.string.editor_adjust_black_point_desc
    ),
    SATURATION(
        labelRes = R.string.editor_adjust_saturation,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_palette,
        descriptionRes = R.string.editor_adjust_saturation_desc
    ),
    WARMTH(
        labelRes = R.string.editor_adjust_warmth,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_wb_twilight,
        descriptionRes = R.string.editor_adjust_warmth_desc
    ),
    TINT(
        labelRes = R.string.editor_adjust_tint,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_palette,
        descriptionRes = R.string.editor_adjust_tint_desc
    ),
    SKIN_TONE(
        labelRes = R.string.editor_adjust_skin_tone,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_person,
        descriptionRes = R.string.editor_adjust_skin_tone_desc
    ),
    BLUE_TONE(
        labelRes = R.string.editor_adjust_blue_tone,
        minValue = -100f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_cloud,
        descriptionRes = R.string.editor_adjust_blue_tone_desc
    ),
    VIGNETTE(
        labelRes = R.string.editor_adjust_vignette,
        minValue = 0f,
        maxValue = 100f,
        defaultValue = 0f,
        iconRes = R.drawable.ic_ms_thin_center_focus_strong,
        descriptionRes = R.string.editor_adjust_vignette_desc
    );

    val range: ClosedFloatingPointRange<Float>
        get() = minValue..maxValue
}

/**
 * Immutable tuning parameters holding values for all 13 image adjustments.
 */
data class TuneValues(
    val brightness: Float = 0f,
    val contrast: Float = 0f,
    val tone: Float = 0f,
    val whitePoint: Float = 0f,
    val highlights: Float = 0f,
    val shadows: Float = 0f,
    val blackPoint: Float = 0f,
    val saturation: Float = 0f,
    val warmth: Float = 0f,
    val tint: Float = 0f,
    val skinTone: Float = 0f,
    val blueTone: Float = 0f,
    val vignette: Float = 0f
) {
    fun getValue(tool: AdjustTool): Float = when (tool) {
        AdjustTool.BRIGHTNESS -> brightness
        AdjustTool.CONTRAST -> contrast
        AdjustTool.TONE -> tone
        AdjustTool.WHITE_POINT -> whitePoint
        AdjustTool.HIGHLIGHTS -> highlights
        AdjustTool.SHADOWS -> shadows
        AdjustTool.BLACK_POINT -> blackPoint
        AdjustTool.SATURATION -> saturation
        AdjustTool.WARMTH -> warmth
        AdjustTool.TINT -> tint
        AdjustTool.SKIN_TONE -> skinTone
        AdjustTool.BLUE_TONE -> blueTone
        AdjustTool.VIGNETTE -> vignette
    }

    fun withValue(tool: AdjustTool, value: Float): TuneValues {
        val clamped = value.coerceIn(tool.minValue, tool.maxValue)
        return when (tool) {
            AdjustTool.BRIGHTNESS -> copy(brightness = clamped)
            AdjustTool.CONTRAST -> copy(contrast = clamped)
            AdjustTool.TONE -> copy(tone = clamped)
            AdjustTool.WHITE_POINT -> copy(whitePoint = clamped)
            AdjustTool.HIGHLIGHTS -> copy(highlights = clamped)
            AdjustTool.SHADOWS -> copy(shadows = clamped)
            AdjustTool.BLACK_POINT -> copy(blackPoint = clamped)
            AdjustTool.SATURATION -> copy(saturation = clamped)
            AdjustTool.WARMTH -> copy(warmth = clamped)
            AdjustTool.TINT -> copy(tint = clamped)
            AdjustTool.SKIN_TONE -> copy(skinTone = clamped)
            AdjustTool.BLUE_TONE -> copy(blueTone = clamped)
            AdjustTool.VIGNETTE -> copy(vignette = clamped)
        }
    }

    fun isToolModified(tool: AdjustTool, threshold: Float = 0.001f): Boolean {
        return abs(getValue(tool) - tool.defaultValue) > threshold
    }

    fun isDefault(threshold: Float = 0.001f): Boolean {
        return AdjustTool.entries.none { isToolModified(it, threshold) }
    }

    fun reset(tool: AdjustTool): TuneValues {
        return withValue(tool, tool.defaultValue)
    }

    fun resetAll(): TuneValues = TuneValues()
}
