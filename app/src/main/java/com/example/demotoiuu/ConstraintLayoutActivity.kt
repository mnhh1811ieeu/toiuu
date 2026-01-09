package com.example.demotoiuu

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity

class ConstraintLayoutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- BẮT ĐẦU ĐO 10 LẦN ---
        var totalTimeNano: Long = 0
        val loopCount = 10

        for (i in 1..loopCount) {
            val start = System.nanoTime()

            // Nạp layout tối ưu
            layoutInflater.inflate(R.layout.constain, null)

            val end = System.nanoTime()
            totalTimeNano += (end - start)
        }

        val averageTimeMs = (totalTimeNano / loopCount) / 1_000_000.0

        // --- HIỂN THỊ KẾT QUẢ ---
        setContentView(R.layout.constain)

        window.decorView.post {
            // Định dạng số lẻ 3 chữ số (ví dụ: 12.543 ms)
            val message = "Constraint Layout (Trung bình 10 lần): ${String.format("%.3f", averageTimeMs)} ms"
            Log.d("PerformanceTest", message)
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        }
    }
}