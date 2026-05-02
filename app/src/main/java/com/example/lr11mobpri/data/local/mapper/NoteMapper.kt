package com.example.lr11mobpri.data.local.mapper

import com.example.lr11mobpri.data.local.entity.NoteEntity
import com.example.lr11mobpri.domain.model.Note

fun NoteEntity.toDomain(): Note = Note(
    id = id,
    title = title,
    content = content,
    createdAt = createdAt
)

fun Note.toEntity(): NoteEntity = NoteEntity(
    id = id,
    title = title,
    content = content,
    createdAt = createdAt
)