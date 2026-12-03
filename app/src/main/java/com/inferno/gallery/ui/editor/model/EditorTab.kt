package com.inferno.gallery.ui.editor.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.inferno.gallery.R

enum class EditorTab(
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val iconRes: Int
) {
    AUTO(R.string.editor_tab_auto, R.drawable.ic_ms_thin_auto_fix_high),
    CROP(R.string.editor_tab_crop, R.drawable.ic_ms_thin_crop),
    ADJUST(R.string.editor_tab_adjust, R.drawable.ic_ms_thin_tune),
    MARKUP(R.string.editor_tab_markup, R.drawable.ic_ms_thin_edit),
    FILTERS(R.string.editor_tab_filters, R.drawable.ic_ms_thin_palette),
    MORE(R.string.editor_tab_more, R.drawable.ic_ms_thin_more_horiz)
}
