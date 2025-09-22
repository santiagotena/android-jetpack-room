package com.example.jetcomposedatabase.data.repository

import com.example.jetcomposedatabase.data.local.dao.NoteDao
import com.example.jetcomposedatabase.data.local.entity.Note

class NoteRepository(private val noteDao: NoteDao) {
    val allNotes = noteDao.getAllNotes()

    suspend fun insert(note: Note) = noteDao.insert(note)
    suspend fun delete(note: Note) = noteDao.delete(note)
}
