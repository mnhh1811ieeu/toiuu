package com.example.demotoiuu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BookListScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF0F0F0)) // Nền xám giống XML
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Lặp lại 5 lần
        repeat(5) { index ->
            ComplexBookItem(index + 1)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun ComplexBookItem(index: Int) {
    // --- CẤU HÌNH MÀU SẮC GIỐNG XML Ở ĐÂY ---

    // 1. Nếu bên XML nút của bạn màu TÍM (Mặc định Android), dùng mã này:
    val buttonColorXML = Color(0xFF6200EE)

    // 2. Nếu bên XML nút của bạn màu XANH (Blue), hãy đổi thành mã này:
    // val buttonColorXML = Color(0xFF2196F3)

    // Tạo style màu cho nút
    val myButtonColors = ButtonDefaults.buttonColors(
        containerColor = buttonColorXML, // Màu nền nút
        contentColor = Color.White       // Màu chữ trắng
    )
    // -----------------------------------------

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, shape = RoundedCornerShape(0.dp))
            .background(Color.White)
            .padding(8.dp)
    ) {
        // Phần trên: Ảnh và Text
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .weight(3f)
                    .height(150.dp)
                    .background(Color(0xFFDDDDDD)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = null,
                    contentScale = ContentScale.None,
                    modifier = Modifier.size(48.dp)
                )
            }

            Column(
                modifier = Modifier
                    .weight(7f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = "Sách $index: Jetpack Compose Đồng Bộ",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "TG: Google Team",
                        color = Color(0xFF666666),
                        modifier = Modifier.weight(1f)
                    )
                    Text(text = "⭐⭐⭐⭐⭐", color = Color(0xFFFF9800))
                }

                Text(
                    text = "Mô tả: Các nút bấm bên dưới đã được chỉnh màu hardcode để giống hệt bên XML...",
                    modifier = Modifier.padding(top = 8.dp),
                    maxLines = 3,
                    color = Color.Black,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Phần dưới: 4 Nút bấm (Đã áp dụng màu XML)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Nút 1: Đọc
            Button(
                onClick = {},
                modifier = Modifier.weight(1f).height(40.dp),
                shape = RoundedCornerShape(4.dp), // Bo góc 4dp giống mặc định XML
                contentPadding = PaddingValues(0.dp),
                colors = myButtonColors // <--- Áp dụng màu ở đây
            ) {
                Text("Đọc", fontSize = 12.sp)
            }

            // Nút 2: Nghe
            Button(
                onClick = {},
                modifier = Modifier.weight(1f).height(40.dp),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(0.dp),
                colors = myButtonColors
            ) {
                Text("Nghe", fontSize = 12.sp)
            }

            // Nút 3: Lưu
            Button(
                onClick = {},
                modifier = Modifier.weight(1f).height(40.dp),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(0.dp),
                colors = myButtonColors
            ) {
                Text("Lưu", fontSize = 12.sp)
            }

            // Nút 4: Share
            Button(
                onClick = {},
                modifier = Modifier.weight(1f).height(40.dp),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(0.dp),
                colors = myButtonColors
            ) {
                Text("Share", fontSize = 12.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBookList() {
    BookListScreen()
}