package com.example.edgedetect

import android.content.Context
import android.view.TextureView

// Minimal placeholder: implement Camera2 or Camera1 capture, stream frames to a callback.
class CameraHandler(val ctx: Context, val view: TextureView, val onFrame: (ByteArray)->Unit) {
    init {
        // TODO: implement camera initialization and frame capture.
    }
}
