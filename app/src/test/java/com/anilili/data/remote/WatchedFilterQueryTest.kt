package com.anilili.data.remote

import com.anilili.data.model.DiscoverFilters
import com.anilili.data.model.WatchedFilter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class WatchedFilterQueryTest {

    @Test
    fun `watched filtering does not add private IDs to AniList variables`() {
        val variables = discoverVariables(
            filters = DiscoverFilters(hideWatched = WatchedFilter.COMPLETED),
            page = 1,
            perPage = 30,
            hideAdult = false,
        )
        assertFalse("excludedIds" in variables)
    }

    @Test
    fun `the watched filter counts on the filter badge`() {
        assertEquals(0, DiscoverFilters().activeCount)
        assertEquals(1, DiscoverFilters(hideWatched = WatchedFilter.COMPLETED).activeCount)
    }
}
