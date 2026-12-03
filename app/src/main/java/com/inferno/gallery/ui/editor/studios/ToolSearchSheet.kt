package com.inferno.gallery.ui.editor.studios

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.inferno.gallery.R
import com.inferno.gallery.ui.editor.model.EditorTab

/**
 * Representation of an individual tool in the editor tool catalog.
 */
data class EditorToolItem(
    val id: String,
    @param:StringRes val nameRes: Int,
    @param:StringRes val descriptionRes: Int,
    @param:DrawableRes val iconRes: Int,
    val tab: EditorTab,
    val keywords: List<String> = emptyList()
)

data class LocalizedEditorTool(
    val item: EditorToolItem,
    val name: String,
    val description: String,
    val tabLabel: String
)

/**
 * Catalog of all editing tools available in Photo Editor with rich search indexing.
 */
object ToolSearchCatalog {
    val ALL_TOOLS: List<EditorToolItem> = listOf(
        // ── Auto Suggestions ──
        EditorToolItem(
            id = "auto_enhance",
            nameRes = R.string.editor_tool_auto_enhance_name,
            descriptionRes = R.string.editor_tool_auto_enhance_desc,
            iconRes = R.drawable.ic_ms_thin_auto_fix_high,
            tab = EditorTab.AUTO,
            keywords = listOf("auto", "enhance", "fix", "magic", "smart", "one-tap", "automatic")
        ),
        EditorToolItem(
            id = "auto_dynamic",
            nameRes = R.string.editor_tool_auto_dynamic_name,
            descriptionRes = R.string.editor_tool_auto_dynamic_desc,
            iconRes = R.drawable.ic_ms_thin_auto_fix_high,
            tab = EditorTab.AUTO,
            keywords = listOf("dynamic", "hdr", "vibrance", "shadow boost", "punch")
        ),

        // ── Crop Studio Tools ──
        EditorToolItem(
            id = "crop_aspect",
            nameRes = R.string.editor_tool_crop_aspect_name,
            descriptionRes = R.string.editor_tool_crop_aspect_desc,
            iconRes = R.drawable.ic_ms_thin_crop,
            tab = EditorTab.CROP,
            keywords = listOf("crop", "aspect", "ratio", "framing", "cut", "resize", "square", "16:9", "4:3")
        ),
        EditorToolItem(
            id = "straighten",
            nameRes = R.string.editor_tool_straighten_name,
            descriptionRes = R.string.editor_tool_straighten_desc,
            iconRes = R.drawable.ic_ms_thin_straighten,
            tab = EditorTab.CROP,
            keywords = listOf("straighten", "level", "horizon", "angle", "tilt", "ruler", "framing")
        ),
        EditorToolItem(
            id = "rotate",
            nameRes = R.string.editor_tool_rotate_name,
            descriptionRes = R.string.editor_tool_rotate_desc,
            iconRes = R.drawable.ic_ms_thin_rotate_90_degrees_ccw,
            tab = EditorTab.CROP,
            keywords = listOf("rotate", "turn", "orientation", "ccw", "spin")
        ),
        EditorToolItem(
            id = "mirror",
            nameRes = R.string.editor_tool_mirror_name,
            descriptionRes = R.string.editor_tool_mirror_desc,
            iconRes = R.drawable.ic_ms_thin_flip,
            tab = EditorTab.CROP,
            keywords = listOf("mirror", "flip", "invert", "horizontal flip", "reverse")
        ),
        EditorToolItem(
            id = "perspective",
            nameRes = R.string.editor_tool_perspective_name,
            descriptionRes = R.string.editor_tool_perspective_desc,
            iconRes = R.drawable.ic_ms_thin_perspective,
            tab = EditorTab.CROP,
            keywords = listOf("perspective", "keystone", "tilt", "skew", "geometry", "vertical", "horizontal")
        ),
        EditorToolItem(
            id = "reset_crop",
            nameRes = R.string.editor_tool_reset_crop_name,
            descriptionRes = R.string.editor_tool_reset_crop_desc,
            iconRes = R.drawable.ic_ms_thin_refresh,
            tab = EditorTab.CROP,
            keywords = listOf("reset", "clear", "revert", "original", "undo crop")
        ),

        // ── Adjust Studio Tools (13) ──
        EditorToolItem(
            id = "brightness",
            nameRes = R.string.editor_tool_brightness_name,
            descriptionRes = R.string.editor_tool_brightness_desc,
            iconRes = R.drawable.ic_ms_thin_light_mode,
            tab = EditorTab.ADJUST,
            keywords = listOf("brightness", "light", "dark", "exposure", "illumination")
        ),
        EditorToolItem(
            id = "contrast",
            nameRes = R.string.editor_tool_contrast_name,
            descriptionRes = R.string.editor_tool_contrast_desc,
            iconRes = R.drawable.ic_ms_thin_contrast,
            tab = EditorTab.ADJUST,
            keywords = listOf("contrast", "punch", "pop", "range", "dynamics")
        ),
        EditorToolItem(
            id = "tone",
            nameRes = R.string.editor_tool_tone_name,
            descriptionRes = R.string.editor_tool_tone_desc,
            iconRes = R.drawable.ic_ms_thin_auto_fix_high,
            tab = EditorTab.ADJUST,
            keywords = listOf("tone", "hdr", "dynamic range", "local contrast", "clarity", "details")
        ),
        EditorToolItem(
            id = "white_point",
            nameRes = R.string.editor_tool_white_point_name,
            descriptionRes = R.string.editor_tool_white_point_desc,
            iconRes = R.drawable.ic_ms_thin_circle,
            tab = EditorTab.ADJUST,
            keywords = listOf("white point", "white", "peak brightness", "blown out", "clipping")
        ),
        EditorToolItem(
            id = "highlights",
            nameRes = R.string.editor_tool_highlights_name,
            descriptionRes = R.string.editor_tool_highlights_desc,
            iconRes = R.drawable.ic_ms_thin_brightness_medium,
            tab = EditorTab.ADJUST,
            keywords = listOf("highlights", "bright details", "sky", "recover", "glare")
        ),
        EditorToolItem(
            id = "shadows",
            nameRes = R.string.editor_tool_shadows_name,
            descriptionRes = R.string.editor_tool_shadows_desc,
            iconRes = R.drawable.ic_ms_thin_brightness_low,
            tab = EditorTab.ADJUST,
            keywords = listOf("shadows", "dark details", "lift shadows", "underexposed")
        ),
        EditorToolItem(
            id = "black_point",
            nameRes = R.string.editor_tool_black_point_name,
            descriptionRes = R.string.editor_tool_black_point_desc,
            iconRes = R.drawable.ic_ms_thin_circle,
            tab = EditorTab.ADJUST,
            keywords = listOf("black point", "black", "pure black", "shadow floor", "crush")
        ),
        EditorToolItem(
            id = "saturation",
            nameRes = R.string.editor_tool_saturation_name,
            descriptionRes = R.string.editor_tool_saturation_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.ADJUST,
            keywords = listOf("saturation", "vibrancy", "color intensity", "vivid", "colorful")
        ),
        EditorToolItem(
            id = "warmth",
            nameRes = R.string.editor_tool_warmth_name,
            descriptionRes = R.string.editor_tool_warmth_desc,
            iconRes = R.drawable.ic_ms_thin_wb_twilight,
            tab = EditorTab.ADJUST,
            keywords = listOf("warmth", "temperature", "cool", "kelvin", "golden", "amber", "blue")
        ),
        EditorToolItem(
            id = "tint",
            nameRes = R.string.editor_tool_tint_name,
            descriptionRes = R.string.editor_tool_tint_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.ADJUST,
            keywords = listOf("tint", "green", "magenta", "color balance", "white balance")
        ),
        EditorToolItem(
            id = "skin_tone",
            nameRes = R.string.editor_tool_skin_tone_name,
            descriptionRes = R.string.editor_tool_skin_tone_desc,
            iconRes = R.drawable.ic_ms_thin_person,
            tab = EditorTab.ADJUST,
            keywords = listOf("skin tone", "skin", "portrait", "face", "complexion")
        ),
        EditorToolItem(
            id = "blue_tone",
            nameRes = R.string.editor_tool_blue_tone_name,
            descriptionRes = R.string.editor_tool_blue_tone_desc,
            iconRes = R.drawable.ic_ms_thin_cloud,
            tab = EditorTab.ADJUST,
            keywords = listOf("blue tone", "sky", "water", "ocean", "blue", "cyan")
        ),
        EditorToolItem(
            id = "vignette",
            nameRes = R.string.editor_tool_vignette_name,
            descriptionRes = R.string.editor_tool_vignette_desc,
            iconRes = R.drawable.ic_ms_thin_center_focus_strong,
            tab = EditorTab.ADJUST,
            keywords = listOf("vignette", "edges", "border", "radial", "fade", "corner darkening")
        ),

        // ── Filter Presets ──
        EditorToolItem(
            id = "filters_overview",
            nameRes = R.string.editor_tool_filters_overview_name,
            descriptionRes = R.string.editor_tool_filters_overview_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("filters", "presets", "styles", "color grade", "lut")
        ),
        EditorToolItem(
            id = "filter_original",
            nameRes = R.string.editor_tool_filter_original_name,
            descriptionRes = R.string.editor_tool_filter_original_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("original", "none", "natural", "reset filter")
        ),
        EditorToolItem(
            id = "filter_lite",
            nameRes = R.string.editor_tool_filter_lite_name,
            descriptionRes = R.string.editor_tool_filter_lite_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("lite", "film", "clean", "subtle", "soft")
        ),
        EditorToolItem(
            id = "filter_playa",
            nameRes = R.string.editor_tool_filter_playa_name,
            descriptionRes = R.string.editor_tool_filter_playa_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("playa", "warm", "golden hour", "amber", "beach")
        ),
        EditorToolItem(
            id = "filter_honey",
            nameRes = R.string.editor_tool_filter_honey_name,
            descriptionRes = R.string.editor_tool_filter_honey_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("honey", "warm", "rich", "golden", "contrast")
        ),
        EditorToolItem(
            id = "filter_isla",
            nameRes = R.string.editor_tool_filter_isla_name,
            descriptionRes = R.string.editor_tool_filter_isla_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("isla", "tropical", "vibrant", "blue", "green", "vacation")
        ),
        EditorToolItem(
            id = "filter_desert",
            nameRes = R.string.editor_tool_filter_desert_name,
            descriptionRes = R.string.editor_tool_filter_desert_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("desert", "sand", "ochre", "muted", "matte")
        ),
        EditorToolItem(
            id = "filter_clay",
            nameRes = R.string.editor_tool_filter_clay_name,
            descriptionRes = R.string.editor_tool_filter_clay_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("clay", "terracotta", "red", "earthy")
        ),
        EditorToolItem(
            id = "filter_palma",
            nameRes = R.string.editor_tool_filter_palma_name,
            descriptionRes = R.string.editor_tool_filter_palma_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("palma", "mediterranean", "cyan", "sky", "clean")
        ),
        EditorToolItem(
            id = "filter_metro",
            nameRes = R.string.editor_tool_filter_metro_name,
            descriptionRes = R.string.editor_tool_filter_metro_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("metro", "urban", "cool", "city", "blue shadows")
        ),
        EditorToolItem(
            id = "filter_eiffel",
            nameRes = R.string.editor_tool_filter_eiffel_name,
            descriptionRes = R.string.editor_tool_filter_eiffel_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("eiffel", "film", "sepia", "paris", "vintage", "moody")
        ),
        EditorToolItem(
            id = "filter_modena",
            nameRes = R.string.editor_tool_filter_modena_name,
            descriptionRes = R.string.editor_tool_filter_modena_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("modena", "high contrast", "deep blacks", "saturated", "bold")
        ),
        EditorToolItem(
            id = "filter_breeze",
            nameRes = R.string.editor_tool_filter_breeze_name,
            descriptionRes = R.string.editor_tool_filter_breeze_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("breeze", "pastel", "airy", "soft", "glow")
        ),
        EditorToolItem(
            id = "filter_vogue",
            nameRes = R.string.editor_tool_filter_vogue_name,
            descriptionRes = R.string.editor_tool_filter_vogue_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("vogue", "black and white", "monochrome", "bw", "fashion", "grayscale")
        ),
        EditorToolItem(
            id = "filter_onyx",
            nameRes = R.string.editor_tool_filter_onyx_name,
            descriptionRes = R.string.editor_tool_filter_onyx_desc,
            iconRes = R.drawable.ic_ms_thin_palette,
            tab = EditorTab.FILTERS,
            keywords = listOf("onyx", "black and white", "cinematic", "bw", "dark", "grayscale")
        ),

        // ── Markup Tools ──
        EditorToolItem(
            id = "markup_pen",
            nameRes = R.string.editor_tool_markup_pen_name,
            descriptionRes = R.string.editor_tool_markup_pen_desc,
            iconRes = R.drawable.ic_ms_thin_edit,
            tab = EditorTab.MARKUP,
            keywords = listOf("pen", "draw", "stroke", "freehand", "doodle", "sketch", "pencil")
        ),
        EditorToolItem(
            id = "markup_highlighter",
            nameRes = R.string.editor_tool_markup_highlighter_name,
            descriptionRes = R.string.editor_tool_markup_highlighter_desc,
            iconRes = R.drawable.ic_ms_thin_edit_note,
            tab = EditorTab.MARKUP,
            keywords = listOf("highlighter", "highlight", "marker", "semi-transparent", "accent")
        ),
        EditorToolItem(
            id = "markup_arrow",
            nameRes = R.string.editor_tool_markup_arrow_name,
            descriptionRes = R.string.editor_tool_markup_arrow_desc,
            iconRes = R.drawable.ic_ms_thin_north_west,
            tab = EditorTab.MARKUP,
            keywords = listOf("arrow", "pointer", "point", "direction", "callout", "annotate")
        ),
        EditorToolItem(
            id = "markup_eraser",
            nameRes = R.string.editor_tool_markup_eraser_name,
            descriptionRes = R.string.editor_tool_markup_eraser_desc,
            iconRes = R.drawable.ic_ms_thin_ink_eraser,
            tab = EditorTab.MARKUP,
            keywords = listOf("eraser", "erase", "rub", "delete", "clear", "remove", "stroke", "draw", "brush", "cleanup")
        ),
        EditorToolItem(
            id = "markup_redact",
            nameRes = R.string.editor_tool_markup_redact_name,
            descriptionRes = R.string.editor_tool_markup_redact_desc,
            iconRes = R.drawable.ic_ms_thin_shield,
            tab = EditorTab.MARKUP,
            keywords = listOf("redact", "mosaic", "pixelate", "blur", "blackout", "privacy", "hide", "censor")
        ),
        EditorToolItem(
            id = "markup_text",
            nameRes = R.string.editor_tool_markup_text_name,
            descriptionRes = R.string.editor_tool_markup_text_desc,
            iconRes = R.drawable.ic_ms_thin_text_fields,
            tab = EditorTab.MARKUP,
            keywords = listOf("text", "font", "caption", "label", "write", "type", "title")
        )
    )

    /**
     * Filters the catalog according to user query with intelligent multi-term matching and relevance scoring.
     */
    fun filterTools(
        query: String,
        tools: List<LocalizedEditorTool>
    ): List<LocalizedEditorTool> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return tools

        val tokens = trimmed.split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (tokens.isEmpty()) return tools

        return tools.filter { tool ->
            val nameLower = tool.name.lowercase()
            val descLower = tool.description.lowercase()
            val tabLower = tool.tabLabel.lowercase()
            val keywordsLower = tool.item.keywords.map { it.lowercase() }

            tokens.all { token ->
                nameLower.contains(token) ||
                descLower.contains(token) ||
                tabLower.contains(token) ||
                keywordsLower.any { it.contains(token) }
            }
        }.sortedByDescending { tool ->
            var score = 0
            val nameLower = tool.name.lowercase()
            if (nameLower == trimmed) score += 100
            else if (nameLower.startsWith(trimmed)) score += 50
            else if (nameLower.contains(trimmed)) score += 25

            if (tool.item.keywords.any { it.equals(trimmed, ignoreCase = true) }) score += 40
            else if (tool.item.keywords.any { it.contains(trimmed, ignoreCase = true) }) score += 20

            if (tool.description.contains(trimmed, ignoreCase = true)) score += 10
            if (tool.tabLabel.contains(trimmed, ignoreCase = true)) score += 5
            score
        }
    }
}

/**
 * Full-screen "Search editing tools" sheet.
 *
 * Provides instant real-time searching through all editor tools, preset filters,
 * crop actions, and markup capabilities, switching directly to the focused tool.
 */
@Composable
fun ToolSearchSheet(
    onSelectTool: (EditorTab, String?) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current
    val localizedTools = remember(context) {
        ToolSearchCatalog.ALL_TOOLS.map { tool ->
            LocalizedEditorTool(
                item = tool,
                name = context.getString(tool.nameRes),
                description = context.getString(tool.descriptionRes),
                tabLabel = context.getString(tool.tab.labelRes)
            )
        }
    }
    val filteredTools = remember(searchQuery, localizedTools) {
        ToolSearchCatalog.filterTools(searchQuery, localizedTools)
    }

    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // ── Top Header Search Bar ──
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_ms_thin_arrow_back),
                        contentDescription = stringResource(R.string.editor_tool_search_close),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.editor_tool_search_title),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },
                    leadingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_ms_thin_search),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    trailingIcon = {
                        AnimatedVisibility(
                            visible = searchQuery.isNotEmpty(),
                            enter = fadeIn(),
                            exit = fadeOut()
                        ) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_ms_thin_close),
                                    contentDescription = stringResource(R.string.editor_tool_search_clear),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = { keyboardController?.hide() }
                    ),
                    shape = CircleShape,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        disabledIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .focusRequester(focusRequester)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ── Tool List or Empty State ──
            if (filteredTools.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                            modifier = Modifier.size(72.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_ms_thin_search),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.editor_tool_search_empty),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = stringResource(R.string.editor_tool_search_hint),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = filteredTools,
                        key = { it.item.id }
                    ) { tool ->
                        ToolListItem(
                            tool = tool,
                            onClick = {
                                onSelectTool(tool.item.tab, tool.item.id)
                                onDismiss()
                            }
                        )
                    }
                }
            }
        }
    }
}

/**
 * Overload accepting [onToolSelected] callback matching alternative plan invocation signatures.
 */
@Composable
fun ToolSearchSheet(
    onToolSelected: (EditorTab, Any?) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
    @Suppress("UNUSED_PARAMETER") marker: Unit = Unit
) = ToolSearchSheet(
    onSelectTool = { tab, id -> onToolSelected(tab, id) },
    onDismiss = onDismiss,
    modifier = modifier
)

@Composable
private fun ToolListItem(
    tool: LocalizedEditorTool,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = Color.Transparent,
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Squircle icon container
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHighest,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = tool.item.iconRes),
                        contentDescription = tool.name,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Tool label and description
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = tool.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = tool.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Category Tab Badge
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                modifier = Modifier.clip(CircleShape)
            ) {
                Text(
                    text = tool.tabLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}
