package com.example.lr11mobpri.domain.repository

import com.example.lr11mobpri.domain.model.Note

interface NoteRepository {
    suspend fun getAllNotes(): Result<List<Note>>
    suspend fun addNote(note: Note): Result<Unit>
    suspend fun deleteNote(note: Note): Result<Unit>
}