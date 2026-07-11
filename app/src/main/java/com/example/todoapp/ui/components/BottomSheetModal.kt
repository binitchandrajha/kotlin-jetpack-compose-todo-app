package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api:: class)
@Composable
fun BottomSheetModal(
    openBottomSheet: Boolean = false,
    onDismiss: () -> Unit = {}
){
   if(openBottomSheet){
       ModalBottomSheet(
           onDismissRequest = onDismiss,
           sheetState = rememberModalBottomSheetState()
       ) {
           Column() {
               Text("Bottom Sheet Modal")
           }
       }
   }
}

@Preview(showBackground = true)
@Composable
fun BottomSheetModalPreview(){
    BottomSheetModal()
}