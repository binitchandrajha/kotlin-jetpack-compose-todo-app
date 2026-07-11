package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddNewTodo(
    text: String,
    onChangeText: (String) -> Unit = {},
    onAdd: () -> Unit = {},
    onCancel: () -> Unit = {}
){
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "Add New Todo",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.size(24.dp))

        AppInput(
            value = text,
            onValueChange = onChangeText
        )

        Spacer(modifier = Modifier.size(24.dp))

        PrimaryButton(
            text = "Add",
            onClick = onAdd
        )
        Spacer(modifier = Modifier.size(16.dp))

        PrimaryButton(
            text = "Cancel",
            isPrimary = false,
            onClick = onCancel
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AddNewTodoPreview(){
    AddNewTodo(
        text = "",
        onChangeText = {}
    )
}