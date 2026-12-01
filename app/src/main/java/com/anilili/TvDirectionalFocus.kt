package com.anilili

import android.view.KeyEvent

internal fun isTvDirectionKey(keyCode: Int): Boolean = when (keyCode) {
    KeyEvent.KEYCODE_DPAD_UP, KeyEvent.KEYCODE_DPAD_DOWN,
    KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.KEYCODE_DPAD_RIGHT -> true
    else -> false
}

// Compose's focus transaction assertion. Match its message because release minification can
// remove the original frame names. Other dispatch exceptions still reach the crash handler.
internal fun isDetachedComposeFocusFailure(failure: IllegalArgumentException): Boolean =
    failure.message == "ActiveParent with no focused child"
