@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.inferno.gallery.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Shape
import com.inferno.gallery.R

/**
 * Material 3 Expressive shapes selectable for individual albums.
 */
data class AlbumShapeItem(
    val id: String,
    val displayName: String,
    val shape: Shape,
    @StringRes val displayNameRes: Int = 0
)

object AlbumShapes {
    const val DEFAULT_ID = "default"

    val items: List<AlbumShapeItem> by lazy {
        listOf(
            AlbumShapeItem(
                id = DEFAULT_ID,
                displayName = "Squircle",
                shape = ShapeLarge,
                displayNameRes = R.string.album_shape_default
            ),
            AlbumShapeItem(
                id = "cookie_12",
                displayName = "Cookie (12)",
                displayNameRes = R.string.album_shape_cookie_12,
                shape = ExpressivePolygonShape(MaterialShapes.Cookie12Sided)
            ),
            AlbumShapeItem(
                id = "cookie_9",
                displayName = "Cookie (9)",
                displayNameRes = R.string.album_shape_cookie_9,
                shape = ExpressivePolygonShape(MaterialShapes.Cookie9Sided)
            ),
            AlbumShapeItem(
                id = "cookie_7",
                displayName = "Cookie (7)",
                displayNameRes = R.string.album_shape_cookie_7,
                shape = ExpressivePolygonShape(MaterialShapes.Cookie7Sided)
            ),
            AlbumShapeItem(
                id = "cookie_6",
                displayName = "Cookie (6)",
                displayNameRes = R.string.album_shape_cookie_6,
                shape = ExpressivePolygonShape(MaterialShapes.Cookie6Sided)
            ),
            AlbumShapeItem(
                id = "cookie_4",
                displayName = "Cookie (4)",
                displayNameRes = R.string.album_shape_cookie_4,
                shape = ExpressivePolygonShape(MaterialShapes.Cookie4Sided)
            ),
            AlbumShapeItem(
                id = "clover_8",
                displayName = "Clover (8)",
                displayNameRes = R.string.album_shape_clover_8,
                shape = ExpressivePolygonShape(MaterialShapes.Clover8Leaf)
            ),
            AlbumShapeItem(
                id = "clover_4",
                displayName = "Clover (4)",
                displayNameRes = R.string.album_shape_clover_4,
                shape = ExpressivePolygonShape(MaterialShapes.Clover4Leaf)
            ),
            AlbumShapeItem(
                id = "sunny",
                displayName = "Sunny",
                displayNameRes = R.string.album_shape_sunny,
                shape = ExpressivePolygonShape(MaterialShapes.Sunny)
            ),
            AlbumShapeItem(
                id = "very_sunny",
                displayName = "Very Sunny",
                displayNameRes = R.string.album_shape_very_sunny,
                shape = ExpressivePolygonShape(MaterialShapes.VerySunny)
            ),
            AlbumShapeItem(
                id = "soft_burst",
                displayName = "Soft Burst",
                displayNameRes = R.string.album_shape_soft_burst,
                shape = ExpressivePolygonShape(MaterialShapes.SoftBurst)
            ),
            AlbumShapeItem(
                id = "burst",
                displayName = "Burst",
                displayNameRes = R.string.album_shape_burst,
                shape = ExpressivePolygonShape(MaterialShapes.Burst)
            ),
            AlbumShapeItem(
                id = "boom",
                displayName = "Boom",
                displayNameRes = R.string.album_shape_boom,
                shape = ExpressivePolygonShape(MaterialShapes.Boom)
            ),
            AlbumShapeItem(
                id = "soft_boom",
                displayName = "Soft Boom",
                displayNameRes = R.string.album_shape_soft_boom,
                shape = ExpressivePolygonShape(MaterialShapes.SoftBoom)
            ),
            AlbumShapeItem(
                id = "flower",
                displayName = "Flower",
                displayNameRes = R.string.album_shape_flower,
                shape = ExpressivePolygonShape(MaterialShapes.Flower)
            ),
            AlbumShapeItem(
                id = "puffy",
                displayName = "Puffy",
                displayNameRes = R.string.album_shape_puffy,
                shape = ExpressivePolygonShape(MaterialShapes.Puffy)
            ),
            AlbumShapeItem(
                id = "puffy_diamond",
                displayName = "Puffy Diamond",
                displayNameRes = R.string.album_shape_puffy_diamond,
                shape = ExpressivePolygonShape(MaterialShapes.PuffyDiamond)
            ),
            AlbumShapeItem(
                id = "pixel_circle",
                displayName = "Pixel Circle",
                displayNameRes = R.string.album_shape_pixel_circle,
                shape = ExpressivePolygonShape(MaterialShapes.PixelCircle)
            ),
            AlbumShapeItem(
                id = "pixel_triangle",
                displayName = "Pixel Triangle",
                displayNameRes = R.string.album_shape_pixel_triangle,
                shape = ExpressivePolygonShape(MaterialShapes.PixelTriangle)
            ),
            AlbumShapeItem(
                id = "bun",
                displayName = "Bun",
                displayNameRes = R.string.album_shape_bun,
                shape = ExpressivePolygonShape(MaterialShapes.Bun)
            ),
            AlbumShapeItem(
                id = "heart",
                displayName = "Heart",
                displayNameRes = R.string.album_shape_heart,
                shape = ExpressivePolygonShape(MaterialShapes.Heart)
            ),
            AlbumShapeItem(
                id = "fan",
                displayName = "Fan",
                displayNameRes = R.string.album_shape_fan,
                shape = ExpressivePolygonShape(MaterialShapes.Fan)
            ),
            AlbumShapeItem(
                id = "arch",
                displayName = "Arch",
                displayNameRes = R.string.album_shape_arch,
                shape = ExpressivePolygonShape(MaterialShapes.Arch)
            ),
            AlbumShapeItem(
                id = "slanted",
                displayName = "Slanted",
                displayNameRes = R.string.album_shape_slanted,
                shape = ExpressivePolygonShape(MaterialShapes.Slanted)
            ),
            AlbumShapeItem(
                id = "gem",
                displayName = "Gem",
                displayNameRes = R.string.album_shape_gem,
                shape = ExpressivePolygonShape(MaterialShapes.Gem)
            ),
            AlbumShapeItem(
                id = "clam_shell",
                displayName = "Clam Shell",
                displayNameRes = R.string.album_shape_clam_shell,
                shape = ExpressivePolygonShape(MaterialShapes.ClamShell)
            ),
            AlbumShapeItem(
                id = "pentagon",
                displayName = "Pentagon",
                displayNameRes = R.string.album_shape_pentagon,
                shape = ExpressivePolygonShape(MaterialShapes.Pentagon)
            ),
            AlbumShapeItem(
                id = "diamond",
                displayName = "Diamond",
                displayNameRes = R.string.album_shape_diamond,
                shape = ExpressivePolygonShape(MaterialShapes.Diamond)
            ),
            AlbumShapeItem(
                id = "diamond_4_point",
                displayName = "Diamond (4-Pt)",
                displayNameRes = R.string.album_shape_diamond_4_point,
                shape = ExpressiveShapes.Diamond4Point
            ),
            AlbumShapeItem(
                id = "triangle",
                displayName = "Triangle",
                displayNameRes = R.string.album_shape_triangle,
                shape = ExpressivePolygonShape(MaterialShapes.Triangle)
            ),
            AlbumShapeItem(
                id = "arrow",
                displayName = "Arrow",
                displayNameRes = R.string.album_shape_arrow,
                shape = ExpressivePolygonShape(MaterialShapes.Arrow)
            ),
            AlbumShapeItem(
                id = "ghostish",
                displayName = "Ghostish",
                displayNameRes = R.string.album_shape_ghostish,
                shape = ExpressivePolygonShape(MaterialShapes.Ghostish)
            ),
            AlbumShapeItem(
                id = "semi_circle",
                displayName = "Semi Circle",
                displayNameRes = R.string.album_shape_semi_circle,
                shape = ExpressivePolygonShape(MaterialShapes.SemiCircle)
            ),
            AlbumShapeItem(
                id = "oval",
                displayName = "Oval",
                displayNameRes = R.string.album_shape_oval,
                shape = ExpressivePolygonShape(MaterialShapes.Oval)
            ),
            AlbumShapeItem(
                id = "pill",
                displayName = "Pill",
                displayNameRes = R.string.album_shape_pill,
                shape = ExpressivePolygonShape(MaterialShapes.Pill)
            ),
            AlbumShapeItem(
                id = "square",
                displayName = "Square",
                displayNameRes = R.string.album_shape_square,
                shape = ExpressivePolygonShape(MaterialShapes.Square)
            ),
            AlbumShapeItem(
                id = "hexalobe",
                displayName = "Hexalobe",
                displayNameRes = R.string.album_shape_hexalobe,
                shape = ExpressiveShapes.Hexalobe
            ),
            AlbumShapeItem(
                id = "scallop",
                displayName = "Scallop",
                displayNameRes = R.string.album_shape_scallop,
                shape = ExpressiveShapes.Scallop
            ),
            AlbumShapeItem(
                id = "circle",
                displayName = "Circle",
                displayNameRes = R.string.album_shape_circle,
                shape = CircleShape
            )
        )
    }

    private val shapeMap: Map<String, Shape> by lazy {
        items.associate { it.id to it.shape }
    }

    fun getShape(id: String?): Shape {
        if (id == null || id == DEFAULT_ID) return ShapeLarge
        return shapeMap[id] ?: ShapeLarge
    }
}
