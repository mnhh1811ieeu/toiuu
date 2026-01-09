package com.example.demotoiuu // Đảm bảo đúng package

import android.content.Intent
import android.os.Bundle
import android.widget.Button // Nhớ import cái này
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)

        // SỬA LỖI 1: Thêm <Button> vào sau findViewById để sửa lỗi "Cannot infer type"
        // SỬA LỖI 2: Đảm bảo class NestedLayoutActivity đã tồn tại
        val btnNested = findViewById<Button>(R.id.btn_nested)
        btnNested.setOnClickListener {
            val intent = Intent(this, NestedLayoutActivity::class.java)
            startActivity(intent)
        }

        val btnConstraint = findViewById<Button>(R.id.btn_constraint)
        btnConstraint.setOnClickListener {
            val intent = Intent(this, ConstraintLayoutActivity::class.java)
            startActivity(intent)
        }

        // SỬA LỖI 3: ComposeActivity sẽ hết báo đỏ nếu bạn làm đúng Bước 1
        val btnCompose = findViewById<Button>(R.id.btn_compose)
        btnCompose.setOnClickListener {
            val intent = Intent(this, ComposeActivity::class.java)
            startActivity(intent)
        }
    }
}