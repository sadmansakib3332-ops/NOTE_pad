package com.example.notepad.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notepad.data.repository.NoteRepository
import com.example.notepad.domain.model.Note
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val notes: List<Note> = emptyList(),
    val searchQuery: String = "",
    val isSearchActive: Boolean = false,
    val recentlyDeletedNote: Note? = null
)

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repo: NoteRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _recentlyDeleted = MutableStateFlow<Note?>(null)
    private val _isSearchActive = MutableStateFlow(false)

    val uiState: StateFlow<HomeUiState> = combine(
        _searchQuery
            .debounce(300)
            .flatMapLatest { query ->
                if (query.isBlank()) repo.getNotes()
                else repo.searchNotes(query)
            },
        _searchQuery,
        _isSearchActive,
        _recentlyDeleted
    ) { notes, query, isSearchActive, recentlyDeleted ->
        HomeUiState(
            notes = notes,
            searchQuery = query,
            isSearchActive = isSearchActive,
            recentlyDeletedNote = recentlyDeleted
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onSearchToggle() {
        _isSearchActive.value = !_isSearchActive.value
        if (!_isSearchActive.value) _searchQuery.value = ""
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repo.deleteNote(note.id)
            _recentlyDeleted.value = note
        }
    }

    fun undoDelete() {
        val note = _recentlyDeleted.value ?: return
        viewModelScope.launch {
            repo.addNote(note)
            _recentlyDeleted.value = null
        }
    }

    fun clearRecentlyDeleted() {
        _recentlyDeleted.value = null
    }
}
