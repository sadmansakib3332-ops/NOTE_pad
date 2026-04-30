package com.example.notepad.data.repository

import com.example.notepad.data.local.dao.NoteDao
import com.example.notepad.data.local.entity.toDomain
import com.example.notepad.data.local.entity.toEntity
import com.example.notepad.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepository @Inject constructor(
    private val dao: NoteDao
) {
    fun getNotes(): Flow<List<Note>> =
        dao.getNotes().map { list -> list.map { it.toDomain() } }

    fun searchNotes(query: String): Flow<List<Note>> =
        dao.searchNotes(query).map { list -> list.map { it.toDomain() } }

    suspend fun getNoteById(id: Int): Note? =
        dao.getNoteById(id)?.toDomain()

    suspend fun addNote(note: Note): Long =
        dao.insert(note.toEntity())

    suspend fun updateNote(note: Note) =
        dao.update(note.toEntity())

    suspend fun deleteNote(id: Int) =
        dao.softDelete(id, System.currentTimeMillis())
}
