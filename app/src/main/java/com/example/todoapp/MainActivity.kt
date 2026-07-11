package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoapp.data.TodoSampleData
import com.example.todoapp.model.TodoFilter
import com.example.todoapp.model.TodoItem
import com.example.todoapp.ui.components.AddNewTodo
import com.example.todoapp.ui.components.BottomSheetModal
import com.example.todoapp.ui.components.ConfirmationPopup
import com.example.todoapp.ui.components.FabButton
import com.example.todoapp.ui.components.StatusFilterTabs
import com.example.todoapp.ui.components.TodoItem
import com.example.todoapp.ui.components.ToastMessage
import com.example.todoapp.ui.components.ToastType
import com.example.todoapp.ui.components.TopToast
import com.example.todoapp.ui.theme.TodoAppTheme
import kotlinx.coroutines.delay

@Composable
fun TodoScreen(){
    val todos = remember { mutableStateListOf(*TodoSampleData.todoList.toTypedArray()) }
    var filter by remember { mutableStateOf(TodoFilter.ALL) }

    var openBottomSheet by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }

    var pendingComplete by remember { mutableStateOf<TodoItem?>(null) }
    var pendingDelete by remember { mutableStateOf<TodoItem?>(null) }

    var toast by remember { mutableStateOf<ToastMessage?>(null) }

    LaunchedEffect(toast) {
        if (toast != null) {
            delay(2200)
            toast = null
        }
    }

    fun showToast(message: String, type: ToastType) {
        toast = ToastMessage(message, type)
    }

    fun handleOpenBottomSheet(){
        openBottomSheet = !openBottomSheet
    }

    fun onChangeText(newText: String){
        text = newText
    }

    fun handleToggle(todo: TodoItem) {
        if (todo.isCompleted) {
            showToast("Todo is already marked complete", ToastType.ERROR)
        } else {
            pendingComplete = todo
        }
    }

    fun handleDelete(todo: TodoItem) {
        pendingDelete = todo
    }

    fun handleAdd() {
        if (text.isBlank()) {
            showToast("Todo title cannot be empty", ToastType.ERROR)
            return
        }
        val nextId = (todos.maxOfOrNull { it.id } ?: 0) + 1
        todos.add(TodoItem(id = nextId, title = text, isCompleted = false))
        text = ""
        openBottomSheet = false
        showToast("Todo added successfully", ToastType.SUCCESS)
    }

    fun handleCancelAdd() {
        text = ""
        openBottomSheet = false
    }

    val filteredTodos = todos.filter {
        when (filter) {
            TodoFilter.ALL -> true
            TodoFilter.DONE -> it.isCompleted
            TodoFilter.PENDING -> !it.isCompleted
        }
    }

    Scaffold(modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            FabButton(
                onClick = { handleOpenBottomSheet() },
                modifier = Modifier.padding(bottom = 32.dp, end = 16.dp)
            )
        }
        ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                StatusFilterTabs(selected = filter, onSelect = { filter = it })

                LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
                    items(filteredTodos, key = { it.id }) { todo ->
                        TodoItem(
                            todo = todo,
                            handleToggle = { handleToggle(it) },
                            onDelete = { handleDelete(it) }
                        )
                    }
                }
            }

            toast?.let { t ->
                TopToast(
                    toast = t,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 16.dp)
                )
            }
        }

        BottomSheetModal(
            openBottomSheet = openBottomSheet,
            onDismiss = { handleOpenBottomSheet() },
            content = {
                AddNewTodo(
                    text = text,
                    onChangeText = { onChangeText(it) },
                    onAdd = { handleAdd() },
                    onCancel = { handleCancelAdd() }
                )
            }
        )

        pendingComplete?.let { todo ->
            ConfirmationPopup(
                header = "Mark as complete?",
                description = "\"${todo.title}\" will be marked as complete.",
                confirmText = "Complete",
                confirmButtonColor = Color(0xFF2E7D32),
                icon = Icons.Outlined.CheckCircle,
                onConfirm = {
                    val index = todos.indexOfFirst { it.id == todo.id }
                    if (index != -1) {
                        todos[index] = todos[index].copy(isCompleted = true)
                    }
                    pendingComplete = null
                    showToast("Todo marked as complete", ToastType.SUCCESS)
                },
                onDismiss = { pendingComplete = null }
            )
        }

        pendingDelete?.let { todo ->
            ConfirmationPopup(
                header = "Delete Todo?",
                description = "\"${todo.title}\" will be permanently deleted.",
                onConfirm = {
                    todos.removeAll { it.id == todo.id }
                    pendingDelete = null
                    showToast("Todo deleted", ToastType.SUCCESS)
                },
                onDismiss = { pendingDelete = null }
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoAppTheme { TodoScreen() }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TodoAppTheme { TodoScreen() }
}
