package com.inferno.gallery.data

import androidx.annotation.StringRes
import com.inferno.gallery.R

/**
 * Filter mode applied when browsing media inside an album.
 */
enum class AlbumMediaFilter(@param:StringRes val labelRes: Int) {
    ALL(R.string.album_filter_all),
    PHOTOS(R.string.search_filter_photos),
    VIDEOS(R.string.search_filter_videos),
    FAVORITES(R.string.search_filter_favorites)
}

