package com.anilili.data

import com.anilili.data.model.Media
import com.anilili.data.model.MediaPage
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WatchedBrowsePageTest {
    @Test
    fun fillsAcrossFilteredPagesAndPreservesTheSourceCursor() = runBlocking {
        val calls = mutableListOf<Int>()
        val page = fillWatchedPage(start = 2, hides = { it.id <= 45 }) { number ->
            calls += number
            val firstId = (number - 2) * 30 + 1
            MediaPage((firstId until firstId + 30).map { Media(it) }, true, number, total = 120)
        }

        assertEquals(listOf(2, 3, 4), calls)
        assertEquals((46..90).toList(), page.items.map(Media::id))
        assertEquals(4, page.page)
        assertTrue(page.hasNextPage)
        assertEquals(0, page.total)
    }

    @Test
    fun finishesWhenTheLastPageIsFullyFiltered() = runBlocking {
        val page = fillWatchedPage(start = 1, hides = { true }) { number ->
            MediaPage(listOf(Media(number)), number < 3, number)
        }
        assertEquals(3, page.page)
        assertTrue(page.items.isEmpty())
        assertFalse(page.hasNextPage)
    }
}
