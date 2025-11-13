package com.example.edgedetect

import android.content.Context
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import android.opengl.GLSurfaceView

class GLRenderer(val context: Context) : GLSurfaceView.Renderer {

    private var frameData: ByteArray? = null

    fun updateTexture(data: ByteArray) {
        frameData = data
    }

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        // init GL resources
    }

    override fun onDrawFrame(gl: GL10?) {
        // upload texture and draw (placeholder)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        // viewport changes
    }
}
