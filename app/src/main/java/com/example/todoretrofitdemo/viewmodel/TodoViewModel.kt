package com.example.todoretrofitdemo.viewmodel

import androidx.lifecycle.ViewModel

class TodoViewModel: ViewModel() {
    val todos = mutableListOf<String>()

    init {
        todos.add("List1")
        todos.add("List2")
        todos.add("List3")
    }
}