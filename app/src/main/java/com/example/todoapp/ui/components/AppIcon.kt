package com.example.todoapp.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun AppIcon(
    icon: ImageVector,
    contentDescription: String,
    tint: Color = Color.Blue,
    onClick: () -> Unit = {},
    onlyIcon: Boolean = false
){
    if(onlyIcon){
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint
        )
        return
    }
    IconButton(onClick = onClick) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AppIconPreview(){
    AppIcon(
        icon = Icons.Default.Delete,
        contentDescription = "Delete"
    )
}