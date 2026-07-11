package com.example.todoapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ConfirmationPopup(
    header: String,
    description: String,
    confirmText: String = "Delete",
    cancelText: String = "Cancel",
    confirmButtonColor: Color = Color(0xFFD9534F),
    icon: ImageVector = Icons.Outlined.Delete,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
){
   Dialog(onDismissRequest = onDismiss) {
       Surface(
           shape = RoundedCornerShape(24.dp),
           color = Color.White,
           modifier = Modifier
               .fillMaxWidth()
               .padding(16.dp)
       ) {
           Column(
               modifier = Modifier.padding(24.dp),
               horizontalAlignment = Alignment.CenterHorizontally
           ) {
               // Reusable Icon Section
               Box(
                   modifier = Modifier
                       .size(64.dp)
                       .background(confirmButtonColor.copy(alpha = 0.1f), CircleShape),
                   contentAlignment = Alignment.Center
               ) {
                   Icon(
                       imageVector = icon,
                       contentDescription = null,
                       tint = confirmButtonColor,
                       modifier = Modifier.size(32.dp)
                   )
               }
               Spacer(modifier = Modifier.height(16.dp))

               // Reusable Header
               Text(
                   text = header,
                   fontWeight = FontWeight.Bold,
                   fontSize = 20.sp,
                   color = Color.Black
               )

               Spacer(modifier = Modifier.height(8.dp))

               // Reusable Description
               Text(
                   text = description,
                   textAlign = TextAlign.Center,
                   color = Color.Gray,
                   fontSize = 15.sp
               )

               Spacer(modifier = Modifier.height(24.dp))

               Row(
                   modifier = Modifier.fillMaxWidth(),
                   horizontalArrangement = Arrangement.spacedBy(12.dp)
               ) {
                   // Reusable Cancel Button
                   OutlinedButton(
                       onClick = onDismiss,
                       modifier = Modifier
                           .weight(1f)
                           .height(50.dp),
                       shape = RoundedCornerShape(12.dp),
                       border = BorderStroke(1.dp, Color(0xFFE0E0E0))
                   ) {
                       Text(cancelText, color = Color.Black)
                   }

                   // Reusable Confirm Button
                   Button(
                       onClick = onConfirm,
                       modifier = Modifier
                           .weight(1f)
                           .height(50.dp),
                       shape = RoundedCornerShape(12.dp),
                       colors = ButtonDefaults.buttonColors(
                           containerColor = confirmButtonColor
                       )
                   ) {
                       Text(confirmText, color = Color.White)
                   }
               }
           }
       }
   }
}

@Preview
@Composable
fun ConfirmationPopupPreview(){
    ConfirmationPopup(
        header = "Delete Todo?",
        description = "“Buy groceries” will be permanently deleted.",
        onConfirm = {},
        onDismiss = {}
    )
}
