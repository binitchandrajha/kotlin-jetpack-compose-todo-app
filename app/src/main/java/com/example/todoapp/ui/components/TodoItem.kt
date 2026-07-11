package com.example.todoapp.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todoapp.model.TodoItem

@Composable
fun TodoItem(
    todo: TodoItem,
    handleToggle : (TodoItem) -> Unit,
    onDelete: (TodoItem) -> Unit = {},
){
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ){
                AppRadioButton (
                    selected = todo.isCompleted,
                    onClick = {
                        handleToggle(todo)
                    }
                )
                Text(text = todo.title)
            }

            Row() {
               AppIcon(
                   icon = Icons.Default.Delete,
                   contentDescription = "Delete",
                   tint = Color.Red,
                   onClick = { onDelete(todo) }
               )
                AppIcon(
                    icon = Icons.Default.Edit,
                    contentDescription = "Edit"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TodoItemPreview(){
    TodoItem(
        todo = TodoItem(1, "Buy groceries", false),
        handleToggle = { todo ->
            print(todo)
        }
    )
}