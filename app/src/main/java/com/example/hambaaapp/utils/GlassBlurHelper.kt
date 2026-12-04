package com.example.hambaaapp.utils

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import android.view.View

object GlassBlurHelper {
    /**
     * Applies a frosted glass blur effect to a View on Android 12+ (API 31+),
     * with a safe translucent fallback for older API levels.
     */
    fun applyBlur(view: View, radiusX: Float = 25f, radiusY: Float = 25f) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            view.setRenderEffect(
                RenderEffect.createBlurEffect(
                    radiusX,
                    radiusY,
                    Shader.TileMode.CLAMP
                )
            )
        } else {
            // Safe fallback for pre-Android 12 devices (translucent styling via drawable background)
            view.alpha = 0.95f
        }
    }

    fun clearBlur(view: View) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            view.setRenderEffect(null)
        }
    }
}
