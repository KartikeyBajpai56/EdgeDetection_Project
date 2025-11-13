package com.example.edgedetect

import android.os.Bundle
import android.view.TextureView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var textureView: TextureView
    // private lateinit var renderer: GLRenderer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContentView(R.layout.activity_main)
        // Initialize camera handler and renderer here (placeholders)

        // Example native call
        // val dummy = ByteArray(10)
        // val out = processFrameJNI(dummy)
    }

    external fun processFrameJNI(frameData: ByteArray): ByteArray

    companion object {
        init {
            System.loadLibrary("native-lib")
        }
    }
}
