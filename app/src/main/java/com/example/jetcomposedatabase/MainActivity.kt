package com.example.jetcomposedatabase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.jetcomposedatabase.data.local.AppDatabase
import com.example.jetcomposedatabase.data.repository.NoteRepository
import com.example.jetcomposedatabase.ui.screens.NoteScreen
import com.example.jetcomposedatabase.viewmodel.NoteViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "app_db").build()
        val repository = NoteRepository(db.noteDao())

        val factory = object : ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return NoteViewModel(repository) as T
            }
        }

        setContent {
            val viewModel = ViewModelProvider(this, factory).get(NoteViewModel::class.java)
            NoteScreen(viewModel)
        }

    }
}
    