package com.example.lr11mobpri.domain.usecase

import com.example.lr11mobpri.domain.model.Note
import com.example.lr11mobpri.domain.repository.NoteRepository
import javax.inject.Inject

class AddNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(note: Note): Result<Unit> {
        if (note.title.isBlank()) {
            return Result.failure(IllegalArgumentException("Заголовок не может быть пустым"))
        }
        return repository.addNote(note)
    }
}