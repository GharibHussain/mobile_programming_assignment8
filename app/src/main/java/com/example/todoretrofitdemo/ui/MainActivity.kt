package com.example.todoretrofitdemo.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoretrofitdemo.model.Todo
import com.example.todoretrofitdemo.viewmodel.TodoUIState
import com.example.todoretrofitdemo.viewmodel.TodoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _root_ide_package_.com.example.todoretrofitdemo.ui.theme.TodoRetrofitDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TodoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = "Loading")
}

@Composable
fun ErrorScreen(modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = "Error retrieving data from API.")
}

@Composable
fun TodoScreen(modifier: Modifier = Modifier, todoViewModel: TodoViewModel = viewModel()) {
    when(val uiState = todoViewModel.todoUIState) {
        is TodoUIState.Loading -> LoadingScreen(modifier)
        is TodoUIState.Success -> TodoList(modifier, todos = uiState.todos)
        is TodoUIState.Error -> ErrorScreen(modifier)
    }
}

@Composable
fun TodoList(modifier: Modifier, todos: List<Todo>) {
    LazyColumn(
        modifier = Modifier.padding(8.dp)
    ) {
        items(todos) { todo ->
            Text(
                text = todo.title,
                modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
            )
            Divider(color = Color.LightGray, thickness = 1.dp)
        }
    }
}

