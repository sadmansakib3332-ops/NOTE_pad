package com.example.notepad.presentation.note

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notepad.data.repository.NoteRepository
import com.example.notepad.domain.model.Note
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NoteUiState(
    val id: Int = 0,
    val title: String = "",
    val content: String = "",
    val isSaved: Boolean = false,
    val isNewNote: Boolean = true
)

@OptIn(FlowPreview::class)
@HiltViewModel
class NoteViewModel @Inject constructor(
    private val repo: NoteRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val noteId: Int = savedStateHandle.get<Int>("noteId") ?: 0

    private val _uiState = MutableStateFlow(NoteUiState(isNewNote = noteId == 0))
    val uiState: StateFlow<NoteUiState> = _uiState.asStateFlow()

    // Auto-save trigger
    private val _autoSaveTrigger = MutableSharedFlow<Unit>(replay = 0)

    init {
        if (noteId != 0) {
            loadNote(noteId)
        }
        setupAutoSave()
    }

    private fun loadNote(id: Int) {
        viewModelScope.launch {
            repo.getNoteById(id)?.let { note ->
                _uiState.update {
                    it.copy(
                        id = note.id,
                        title = note.title,
                        content = note.content,
                        isNewNote = false
                    )
                }
            }
        }
    }

    private fun setupAutoSave() {
        viewModelScope.launch {
            _autoSaveTrigger
                .debounce(1_500)
                .collect { saveNote() }
        }
    }

    fun onTitleChange(value: String) {
        _uiState.update { it.copy(title = value, isSaved = false) }
        triggerAutoSave()
    }

    fun onContentChange(value: String) {
        _uiState.update { it.copy(content = value, isSaved = false) }
        triggerAutoSave()
    }

    private fun triggerAutoSave() {
        viewModelScope.launch { _autoSaveTrigger.emit(Unit) }
    }

    fun saveNote() {
        val state = _uiState.value
        if (state.title.isBlank() && state.content.isBlank()) return

        viewModelScope.launch {
            val now = System.currentTimeMillis()
            if (state.isNewNote && state.id == 0) {
                val newId = repo.addNote(
                    Note(
                        title = state.title,
                        content = state.content,
                        createdAt = now,
                        updatedAt = now
                    )
                )
                _uiState.update { it.copy(id = newId.toInt(), isNewNote = false, isSaved = true) }
            } else {
                repo.updateNote(
                    Note(
                        id = state.id,
                        title = state.title,
                        content = state.content,
                        createdAt = now,
                        updatedAt = now
                    )
                )
                _uiState.update { it.copy(isSaved = true) }
            }
        }
    }
}

