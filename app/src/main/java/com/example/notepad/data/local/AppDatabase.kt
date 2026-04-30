package com.example.notepad.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.notepad.data.local.dao.NoteDao
import com.example.notepad.data.local.entity.NoteEntity

@Database(
    entities = [NoteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
