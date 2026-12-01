package com.anilili

import android.view.KeyEvent
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TvDirectionalFocusTest {
    @Test
    fun onlyArrowKeysQualifyForFocusRecovery() {
        assertTrue(isTvDirectionKey(KeyEvent.KEYCODE_DPAD_UP))
        assertTrue(isTvDirectionKey(KeyEvent.KEYCODE_DPAD_DOWN))
        assertTrue(isTvDirectionKey(KeyEvent.KEYCODE_DPAD_LEFT))
        assertTrue(isTvDirectionKey(KeyEvent.KEYCODE_DPAD_RIGHT))
        assertFalse(isTvDirectionKey(KeyEvent.KEYCODE_DPAD_CENTER))
        assertFalse(isTvDirectionKey(KeyEvent.KEYCODE_BACK))
        assertFalse(isTvDirectionKey(KeyEvent.KEYCODE_VOLUME_DOWN))
    }

    @Test
    fun onlyTheComposeFocusAssertionQualifies() {
        assertTrue(isDetachedComposeFocusFailure(IllegalArgumentException("ActiveParent with no focused child")))
        assertFalse(isDetachedComposeFocusFailure(IllegalArgumentException("Unrelated failure")))
    }
}
