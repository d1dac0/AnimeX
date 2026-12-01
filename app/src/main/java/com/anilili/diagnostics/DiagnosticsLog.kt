package com.anilili.diagnostics

import android.util.Log
import com.anilili.BuildConfig

/** Development logging through Logcat. */
object DiagnosticsLog {
    private const val TAG = "Anilili"

    fun event(message: String) {
        if (BuildConfig.DEBUG) Log.d(TAG, message)
    }

    fun event(
        category: String,
        name: String,
        attributes: Map<String, Any?> = emptyMap(),
        message: String? = null,
    ) {
        if (BuildConfig.DEBUG) Log.d(TAG, "$category/$name: $message $attributes")
    }

    fun throwable(message: String, throwable: Throwable) {
        if (BuildConfig.DEBUG) Log.w(TAG, message, throwable)
    }

    fun failure(
        category: String,
        name: String,
        message: String? = null,
        attributes: Map<String, Any?> = emptyMap(),
        throwable: Throwable? = null,
    ) {
        if (BuildConfig.DEBUG) Log.e(TAG, "$category/$name: $message $attributes", throwable)
    }
}
