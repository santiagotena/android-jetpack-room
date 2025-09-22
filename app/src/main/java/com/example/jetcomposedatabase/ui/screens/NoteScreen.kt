package com.example.jetcomposedatabase.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jetcomposedatabase.data.local.entity.Note
import com.example.jetcomposedatabase.viewmodel.NoteViewModel

@Composable
fun NoteScreen(viewModel: NoteViewModel) {
    val notes by viewModel.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        BasicTextField(
            value = title,
            onValueChange = { title = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
        BasicTextField(
            value = content,
            onValueChange = { content = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
        Button(onClick = {
            if (title.isNotEmpty() && content.isNotEmpty()) {
                viewModel.addNote(title, content)
                title = ""
                content = ""
            }
        }) {
            Text("Add Note")
        }

        Spacer(Modifier.height(16.dp))

        notes.forEach { note ->
            Card(Modifier.fillMaxWidth().padding(4.dp)) {
                Column(Modifier.padding(8.dp)) {
                    Text(note.title, style = MaterialTheme.typography.titleMedium)
                    Text(note.content, style = MaterialTheme.typography.bodyMedium)
                    Button(onClick = { viewModel.deleteNote(note) }) {
                        Text("Delete")
                    }
                }
            }
        }
    }
}
