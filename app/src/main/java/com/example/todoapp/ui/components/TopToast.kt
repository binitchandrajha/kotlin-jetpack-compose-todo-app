package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class ToastType { SUCCESS, ERROR }

data class ToastMessage(val text: String, val type: ToastType)

@Composable
fun TopToast(
    toast: ToastMessage,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (toast.type) {
        ToastType.SUCCESS -> Color(0xFF2E7D32)
        ToastType.ERROR -> Color(0xFFD9534F)
    }
    Surface(
        modifier = modifier.padding(horizontal = 24.dp),
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor,
        shadowElevation = 6.dp
    ) {
        Text(
            text = toast.text,
            color = Color.White,
            fontSize = 14.sp,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)
        )
    }
}
