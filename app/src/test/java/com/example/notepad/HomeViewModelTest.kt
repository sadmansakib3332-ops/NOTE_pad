package com.example.notepad

import com.example.notepad.data.repository.NoteRepository
import com.example.notepad.domain.model.Note
import com.example.notepad.presentation.home.HomeViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.*

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var repository: NoteRepository
    private lateinit var viewModel: HomeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        repository = mock {
            on { getNotes() } doReturn flowOf(emptyList())
            on { searchNotes(any()) } doReturn flowOf(emptyList())
        }
        viewModel = HomeViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state has empty notes list`() = runTest {
        advanceUntilIdle()
        assert(viewModel.uiState.value.notes.isEmpty())
    }

    @Test
    fun `deleteNote calls repository softDelete`() = runTest {
        val note = Note(id = 1, title = "Test", content = "Content",
            createdAt = 0L, updatedAt = 0L)
        viewModel.deleteNote(note)
        advanceUntilIdle()
        verify(repository).deleteNote(1)
    }

    @Test
    fun `undoDelete calls addNote with recently deleted note`() = runTest {
        val note = Note(id = 1, title = "Test", content = "Content",
            createdAt = 0L, updatedAt = 0L)
        viewModel.deleteNote(note)
        advanceUntilIdle()
        viewModel.undoDelete()
        advanceUntilIdle()
        verify(repository).addNote(note)
    }
}
