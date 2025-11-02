package com.example.baitap2


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Đặt tên theme của bạn tại đây nếu có
            ArtSpaceApp()
        }
    }
}


data class ArtWork(
    @DrawableRes val imageResId: Int, // ID tài nguyên hình ảnh
    val title: String,
    val artist: String,
    val year: String
)

val artWorkList = listOf(
    // Thay thế R.drawable.xxx bằng ID ảnh thực tế của bạn
    ArtWork(R.drawable.tranh_1, "Bức tranh Bình minh", "Nguyễn Văn A", "2023"),
    ArtWork(R.drawable.tranh_2, "Thác nước", "Nguyễn Văn B", "2024"),
    ArtWork(R.drawable.tranh_3, "Tĩnh vật Hoa", "Nguyễn Văn C", "2022")
)


@Composable
fun ArtSpaceApp() {
    // Quản lý trạng thái: Lưu trữ chỉ mục (index) của tác phẩm hiện tại
    var currentArtworkIndex by remember { mutableStateOf(0) }

    // Lấy tác phẩm hiện tại từ danh sách
    val currentArtWork = artWorkList[currentArtworkIndex]

    // Logic cho nút "Trước"
    val onPrevClick: () -> Unit = {
        currentArtworkIndex = if (currentArtworkIndex > 0) {
            currentArtworkIndex - 1
        } else {
            artWorkList.size - 1 // Vòng lại tác phẩm cuối
        }
    }

    // Logic cho nút "Tiếp theo"
    val onNextClick: () -> Unit = {
        currentArtworkIndex = if (currentArtworkIndex < artWorkList.size - 1) {
            currentArtworkIndex + 1
        } else {
            0 // Vòng lại tác phẩm đầu tiên
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Hiển thị Tác phẩm
        ArtWorkDisplay(currentArtWork.imageResId)

        Spacer(Modifier.height(30.dp))

        // 2. Hiển thị Thông tin
        ArtWorkInfo(currentArtWork.title, currentArtWork.artist, currentArtWork.year)

        Spacer(Modifier.height(40.dp))

        // 3. Hiển thị Thanh điều khiển
        ArtWorkControls(onPrevClick, onNextClick)
    }
}



@Composable
fun ArtWorkDisplay(@DrawableRes imageResId: Int) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier
            .size(300.dp)
            .padding(16.dp)
            .aspectRatio(1f) // Giữ tỷ lệ 1:1 cho khung
    ) {
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Composable
fun ArtWorkInfo(title: String, artist: String, year: String) {
    Surface(
        shadowElevation = 2.dp,
        modifier = Modifier.padding(horizontal = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            // Tiêu đề
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            // Tác giả và năm
            Row {
                Text(text = artist, fontWeight = FontWeight.Medium)
                Text(text = " ($year)", color = Color.Gray)
            }
        }
    }
}

@Composable
fun ArtWorkControls(
    onPrevClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onPrevClick,
            modifier = Modifier
                .weight(1f)
                .padding(end = 8.dp)
        ) {
            Text("Trước")
        }
        Button(
            onClick = onNextClick,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        ) {
            Text("Tiếp theo")
        }
    }
}