package com.example.todoapp.ui.components

import androidx.compose.material3.RadioButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AppRadioButton(
    selected: Boolean,
    onClick: () -> Unit
){
    RadioButton(selected = selected, onClick = onClick)
}

@Preview(showBackground = true)
@Composable
fun AppRadioButtonPreview(){
    AppRadioButton(
        selected = true,
        onClick = {}
    )
}