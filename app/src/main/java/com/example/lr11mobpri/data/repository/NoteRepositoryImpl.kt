package com.example.lr11mobpri.data.repository

import com.example.lr11mobpri.data.local.AppDatabase
import com.example.lr11mobpri.data.local.mapper.toDomain
import com.example.lr11mobpri.data.local.mapper.toEntity
import com.example.lr11mobpri.domain.model.Note
import com.example.lr11mobpri.domain.repository.NoteRepository
import com.example.lr11mobpri.di.IoDispatcher
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NoteRepositoryImpl @Inject constructor(
    private val database: AppDatabase,
    @IoDispatcher private val ioDispatcher: CoroutineDispatcher
) : NoteRepository {

    override suspend fun getAllNotes(): Result<List<Note>> = withContext(ioDispatcher) {
        try {
            val notes = database.noteDao().getAll().first() // Flow -> List
            Result.success(notes.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addNote(note: Note): Result<Unit> = withContext(ioDispatcher) {
        try {
            database.noteDao().insert(note.toEntity())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteNote(note: Note): Result<Unit> = withContext(ioDispatcher) {
        try {
            database.noteDao().delete(note.toEntity())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}