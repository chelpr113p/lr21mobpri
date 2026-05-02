package com.example.lr11mobpri.presentation.notes

import com.example.lr11mobpri.domain.model.Note

data class NotesUiState(
    val notes: List<Note> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)