package com.example.demo.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.demo.data.Course
import com.google.firebase.firestore.FirebaseFirestore
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCourseScreen(navController: NavController) {
    val db = FirebaseFirestore.getInstance()
    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thêm khóa học mới") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(value = name, onValueChange = { name = it }, label = { Text("Tên khóa học") })
            Spacer(Modifier.height(10.dp))

            TextField(value = duration, onValueChange = { duration = it }, label = { Text("Thời lượng") })
            Spacer(Modifier.height(10.dp))

            TextField(value = description, onValueChange = { description = it }, label = { Text("Mô tả") })
            Spacer(Modifier.height(10.dp))

            TextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("URL hình ảnh") })
            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                    if (name.isNotEmpty() && duration.isNotEmpty()) {
                        val id = UUID.randomUUID().toString()
                        val course = Course(id, name, duration, description, imageUrl)
                        db.collection("Courses").document(id).set(course)
                            .addOnSuccessListener {
                                Toast.makeText(context, "Thêm thành công!", Toast.LENGTH_SHORT).show()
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
                Text("Thêm khóa học")
            }
        }
    }
}
