package com.anilili.data

import com.anilili.data.model.Media
import com.anilili.data.model.MediaPage

/** Consume complete source pages so the next load can resume without dropping any visible titles. */
internal suspend fun fillWatchedPage(
    start: Int,
    hides: (Media) -> Boolean,
    fetch: suspend (Int) -> MediaPage,
): MediaPage {
    val visible = linkedMapOf<Int, Media>()
    var next = start
    while (true) {
        val source = fetch(next)
        source.items.filterNot(hides).forEach { visible.putIfAbsent(it.id, it) }
        if (visible.size >= 30 || !source.hasNextPage) {
            return source.copy(items = visible.values.toList(), page = next, total = 0)
        }
        next++
    }
}
