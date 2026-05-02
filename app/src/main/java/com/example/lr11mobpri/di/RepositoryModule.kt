package com.example.lr11mobpri.di

import com.example.lr11mobpri.data.repository.PostRepositoryImpl
import com.example.lr11mobpri.domain.repository.PostRepository
import com.example.lr11mobpri.data.repository.NoteRepositoryImpl
import com.example.lr11mobpri.domain.repository.NoteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPostRepository(impl: PostRepositoryImpl): PostRepository
    @Binds
    @Singleton
    abstract fun bindNoteRepository(impl: NoteRepositoryImpl): NoteRepository
}