package com.example.todoapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FabButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier.size(56.dp).clip(CircleShape).background(Color.Blue.copy(0.7f)).
        clickable{ onClick() },
        contentAlignment = Alignment.Center
    ){
        AppIcon(
            icon = Icons.Default.Add,
            contentDescription = "Add",
            tint = Color.White,
            onlyIcon = true
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FabButtonPreview(){
    FabButton(
        onClick = {}
    )
}