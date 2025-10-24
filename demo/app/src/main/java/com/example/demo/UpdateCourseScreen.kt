package com.example.demo.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.demo.data.Course
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateCourseScreen(navController: NavController, courseId: String) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    // Trạng thái lưu thông tin khóa học
    var courseName by remember { mutableStateOf("") }
    var courseDuration by remember { mutableStateOf("") }
    var courseDescription by remember { mutableStateOf("") }
    var courseImage by remember { mutableStateOf("") }

    // Lấy dữ liệu khóa học hiện tại
    LaunchedEffect(courseId) {
        if (courseId.isNotEmpty()) {
            db.collection("Courses").document(courseId).get()
                .addOnSuccessListener { document ->
                    val course = document.toObject(Course::class.java)
                    courseName = course?.name ?: ""
                    courseDuration = course?.duration ?: ""
                    courseDescription = course?.description ?: ""
                    courseImage = course?.imageUrl ?: ""
                }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Cập nhật khóa học") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            TextField(
                value = courseName,
                onValueChange = { courseName = it },
                label = { Text("Tên khóa học") },
                textStyle = TextStyle(fontSize = 15.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = courseDuration,
                onValueChange = { courseDuration = it },
                label = { Text("Thời lượng") },
                textStyle = TextStyle(fontSize = 15.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = courseDescription,
                onValueChange = { courseDescription = it },
                label = { Text("Mô tả") },
                textStyle = TextStyle(fontSize = 15.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = courseImage,
                onValueChange = { courseImage = it },
                label = { Text("Link hình ảnh") },
                textStyle = TextStyle(fontSize = 15.sp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    if (courseName.isNotEmpty() && courseDuration.isNotEmpty()) {
                        val updatedCourse = Course(courseId, courseName, courseDuration, courseDescription, courseImage)
                        db.collection("Courses").document(courseId).set(updatedCourse)
                            .addOnSuccessListener {
                                Toast.makeText(context, "Cập nhật thành công!", Toast.LENGTH_SHORT).show()
                                navController.navigate("home")
                            }
                            .addOnFailureListener {
                                Toast.makeText(context, "Lỗi: ${it.message}", Toast.LENGTH_SHORT).show()
                            }
                    } else {
                        Toast.makeText(context, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Lưu thay đổi")
            }
        }
    }
}
