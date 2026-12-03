package com.inferno.gallery.ui.editor

import com.inferno.gallery.ui.editor.model.AdjustTool
import com.inferno.gallery.ui.editor.model.EditorTab
import com.inferno.gallery.ui.editor.model.FilterPreset
import com.inferno.gallery.ui.editor.studios.EditorToolItem
import com.inferno.gallery.ui.editor.studios.LocalizedEditorTool
import com.inferno.gallery.ui.editor.studios.ToolSearchCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ToolSearchTest {

    private val localizedTools = ToolSearchCatalog.ALL_TOOLS.map { tool ->
        LocalizedEditorTool(
            item = tool,
            name = tool.id.replace('_', ' '),
            description = tool.id.replace('_', ' '),
            tabLabel = tool.tab.name
        )
    }

    private fun filter(query: String, tools: List<LocalizedEditorTool> = localizedTools): List<LocalizedEditorTool> =
        ToolSearchCatalog.filterTools(query, tools)

    @Test
    fun testCatalogHasAllRequiredTools() {
        val allTools = ToolSearchCatalog.ALL_TOOLS
        assertTrue("Catalog should contain tools", allTools.isNotEmpty())

        // 1. Check uniqueness of all tool IDs
        val ids = allTools.map { it.id }
        assertEquals("All tool IDs must be unique", ids.size, ids.distinct().size)

        // 2. All tools have valid non-blank properties
        allTools.forEach { tool ->
            assertFalse("Tool ID must not be blank", tool.id.isBlank())
            assertTrue("Tool name resource must be valid for ${tool.id}", tool.nameRes != 0)
            assertTrue("Tool description resource must be valid for ${tool.id}", tool.descriptionRes != 0)
            assertTrue("Icon resource must be valid for ${tool.id}", tool.iconRes != 0)
            assertNotNull("Tab must be defined for ${tool.id}", tool.tab)
        }
    }

    @Test
    fun testCatalogContainsAllThirteenAdjustTools() {
        val allTools = ToolSearchCatalog.ALL_TOOLS
        val adjustTools = allTools.filter { it.tab == EditorTab.ADJUST }
        assertEquals("Must contain 13 adjust tools", 13, adjustTools.size)

        val adjustIds = adjustTools.map { it.id.lowercase() }.toSet()
        val expectedTools = listOf(
            "brightness", "contrast", "tone", "white_point",
            "highlights", "shadows", "black_point", "saturation",
            "warmth", "tint", "skin_tone", "blue_tone", "vignette"
        )
        expectedTools.forEach { expectedId ->
            assertTrue("Catalog must include adjust tool: $expectedId", adjustIds.contains(expectedId))
        }
    }

    @Test
    fun testCatalogContainsCropTools() {
        val allTools = ToolSearchCatalog.ALL_TOOLS
        val cropTools = allTools.filter { it.tab == EditorTab.CROP }
        assertTrue("Crop tools must exist", cropTools.size >= 4)

        val cropIds = cropTools.map { it.id }.toSet()
        assertTrue("Must include crop & aspect", cropIds.contains("crop_aspect"))
        assertTrue("Must include straighten", cropIds.contains("straighten"))
        assertTrue("Must include rotate", cropIds.contains("rotate"))
        assertTrue("Must include perspective", cropIds.contains("perspective"))
    }

    @Test
    fun testCatalogContainsMarkupTools() {
        val allTools = ToolSearchCatalog.ALL_TOOLS
        val markupTools = allTools.filter { it.tab == EditorTab.MARKUP }
        assertTrue("Markup tools must exist", markupTools.size >= 4)

        val markupIds = markupTools.map { it.id }.toSet()
        assertTrue("Must include pen", markupIds.contains("markup_pen"))
        assertTrue("Must include highlighter", markupIds.contains("markup_highlighter"))
        assertTrue("Must include redact", markupIds.contains("markup_redact"))
        assertTrue("Must include text", markupIds.contains("markup_text"))
    }

    @Test
    fun testCatalogContainsFilterPresets() {
        val allTools = ToolSearchCatalog.ALL_TOOLS
        val filterTools = allTools.filter { it.tab == EditorTab.FILTERS }
        assertTrue("Filters tools must exist", filterTools.size >= 14)

        val filterIds = filterTools.map { it.id }.toSet()
        assertTrue("Must include Playa filter", filterIds.contains("filter_playa"))
        assertTrue("Must include Honey filter", filterIds.contains("filter_honey"))
        assertTrue("Must include Isla filter", filterIds.contains("filter_isla"))
        assertTrue("Must include Desert filter", filterIds.contains("filter_desert"))
        assertTrue("Must include Clay filter", filterIds.contains("filter_clay"))
        assertTrue("Must include Palma filter", filterIds.contains("filter_palma"))
        assertTrue("Must include Metro filter", filterIds.contains("filter_metro"))
        assertTrue("Must include Eiffel filter", filterIds.contains("filter_eiffel"))
        assertTrue("Must include Modena filter", filterIds.contains("filter_modena"))
        assertTrue("Must include Breeze filter", filterIds.contains("filter_breeze"))
        assertTrue("Must include Vogue filter", filterIds.contains("filter_vogue"))
        assertTrue("Must include Onyx filter", filterIds.contains("filter_onyx"))
    }

    @Test
    fun testEmptyOrBlankQueryReturnsAllTools() {
        val all = ToolSearchCatalog.ALL_TOOLS
        val emptyResult = filter("")
        assertEquals("Empty query should return all tools", all.size, emptyResult.size)

        val blankResult = filter("   ")
        assertEquals("Blank query should return all tools", all.size, blankResult.size)
    }

    @Test
    fun testCaseInsensitiveSearch() {
        val lowerResults = filter("brightness")
        val upperResults = filter("BRIGHTNESS")
        val mixedResults = filter("BriGhtNess")

        assertFalse("Search should find Brightness", lowerResults.isEmpty())
        assertEquals("Case should not affect result count", lowerResults.size, upperResults.size)
        assertEquals("Case should not affect result count", lowerResults.size, mixedResults.size)
        assertEquals("Top match should be brightness", "brightness", lowerResults.first().item.id)
    }

    @Test
    fun testKeywordSearch() {
        // Redact tool should be found when searching for privacy, blur, or mosaic
        val privacyResults = filter("privacy")
        assertTrue("Searching 'privacy' should find redact", privacyResults.any { it.item.id == "markup_redact" })

        val mosaicResults = filter("mosaic")
        assertTrue("Searching 'mosaic' should find redact", mosaicResults.any { it.item.id == "markup_redact" })

        // Black and white filters should be found when searching 'bw' or 'black and white'
        val bwResults = filter("bw")
        assertTrue("Searching 'bw' should find Vogue or Onyx", bwResults.any { it.item.id == "filter_vogue" || it.item.id == "filter_onyx" })

        // Warmth tool should be found when searching 'kelvin'
        val kelvinResults = filter("kelvin")
        assertTrue("Searching 'kelvin' should find warmth", kelvinResults.any { it.item.id == "warmth" })
    }

    @Test
    fun testDescriptionSearch() {
        val withBrightnessDescription = localizedTools.map { tool ->
            if (tool.item.id == "brightness") {
                tool.copy(description = "lightness or darkness")
            } else {
                tool
            }
        }
        val results = filter("lightness or darkness", withBrightnessDescription)
        assertTrue("Should match Brightness description", results.any { it.item.id == "brightness" })

        val withSkinDescription = localizedTools.map { tool ->
            if (tool.item.id == "skin_tone") {
                tool.copy(description = "specifically for skin tones")
            } else {
                tool
            }
        }
        val skinResults = filter("specifically for skin tones", withSkinDescription)
        assertTrue("Should match Skin tone description", skinResults.any { it.item.id == "skin_tone" })
    }

    @Test
    fun testTabCategorySearch() {
        val cropResults = filter("Crop")
        assertTrue("Searching 'Crop' should return crop tools", cropResults.any { it.item.tab == EditorTab.CROP })

        val adjustResults = filter("Adjust")
        assertTrue("Searching 'Adjust' should return adjust tools", adjustResults.any { it.item.tab == EditorTab.ADJUST })

        val markupResults = filter("Markup")
        assertTrue("Searching 'Markup' should return markup tools", markupResults.any { it.item.tab == EditorTab.MARKUP })
    }

    @Test
    fun testNonMatchingQueryReturnsEmptyList() {
        val results = filter("nonexistent_tool_xyz_12345")
        assertTrue("Non-matching query should return empty list", results.isEmpty())
    }
}
