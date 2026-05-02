package com.example.lr11mobpri.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lr11mobpri.domain.model.Note
import com.example.lr11mobpri.domain.usecase.AddNoteUseCase
import com.example.lr11mobpri.domain.usecase.DeleteNoteUseCase
import com.example.lr11mobpri.domain.usecase.GetNotesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotesUseCase: GetNotesUseCase,
    private val addNoteUseCase: AddNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    fun loadNotes() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            getNotesUseCase()
                .onSuccess { notes ->
                    _uiState.update { it.copy(notes = notes, isLoading = false) }
                }
                .onFailure { e ->
                    _uiState.update { it.copy(isLoading = false, error = e.message ?: "Ошибка загрузки") }
                }
        }
    }

    fun addNote(title: String, content: String) {
        if (title.isBlank()) return
        val newNote = Note(title = title, content = content)
        viewModelScope.launch {
            addNoteUseCase(newNote)
                .onSuccess { loadNotes() }
                .onFailure { e ->
                    _uiState.update { it.copy(error = e.message ?: "Ошибка добавления") }
                }
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            deleteNoteUseCase(note)
                .onSuccess { loadNotes() }
                .onFailure { e ->
                    _uiState.update { it.copy(error = e.message ?: "Ошибка удаления") }
                }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}