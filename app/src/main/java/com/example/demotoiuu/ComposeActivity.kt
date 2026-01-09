package com.example.demotoiuu

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView

class ComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Với Compose, ta đo thời gian "Cold Start" (Khởi động lạnh)
        // Đây là chỉ số quan trọng nhất của Compose
        val startTime = System.nanoTime()

        setContent {
            BookListScreen()

            val view = LocalView.current
            val context = LocalContext.current

            LaunchedEffect(Unit) {
                view.post {
                    val endTime = System.nanoTime()
                    // Tính thời gian render lần đầu
                    val durationMs = (endTime - startTime) / 1_000_000.0

                    val message = "Jetpack Compose (Lần đầu): ${String.format("%.3f", durationMs)} ms"
                    Log.d("PerformanceTest", message)
                    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}