package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.TodoSampleData
import com.example.todoapp.ui.components.FabButton
import com.example.todoapp.ui.components.TodoItem
import com.example.todoapp.ui.theme.TodoAppTheme

@Composable
fun TodoScreen(){
    Scaffold(modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FabButton(
                onClick = {
                    println("Fab Button Clicked....")
                },
                modifier = Modifier.padding(bottom = 32.dp, end = 16.dp)
            )
        }
        ) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding).padding(16.dp)
        ) {
            LazyColumn() {
                items(TodoSampleData.todoList) { todo ->
                    TodoItem(todo, handleToggle = { todoItem -> print(todoItem)})
                }
            }
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoAppTheme {
              TodoScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TodoAppTheme {
       TodoScreen()
    }
}