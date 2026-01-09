package com.example.demotoiuu

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity

class NestedLayoutActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // --- BẮT ĐẦU ĐO 10 LẦN ---
        var totalTimeNano: Long = 0
        val loopCount = 10

        // Chạy vòng lặp nạp giao diện 10 lần (chỉ nạp vào bộ nhớ để đo CPU)
        for (i in 1..loopCount) {
            val start = System.nanoTime()

            // Lệnh này tốn CPU nhất: Phân tích file XML và tạo View
            layoutInflater.inflate(R.layout.linear, null)

            val end = System.nanoTime()
            totalTimeNano += (end - start)
        }

        // Tính trung bình (Đổi từ Nanosecond sang Millisecond)
        val averageTimeMs = (totalTimeNano / loopCount) / 1_000_000.0

        // --- HIỂN THỊ KẾT QUẢ ---
        // Sau khi đo xong thì mới set giao diện thật lên màn hình
        setContentView(R.layout.linear)

        window.decorView.post {
            val message = "Nested Layout (Trung bình 10 lần): ${String.format("%.3f", averageTimeMs)} ms"
            Log.d("PerformanceTest", message)
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        }
    }
}