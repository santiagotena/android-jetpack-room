package com.example.jetcomposedatabase.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.jetcomposedatabase.data.local.dao.NoteDao
import com.example.jetcomposedatabase.data.local.entity.Note

@Database(entities = [Note::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
