package com.example.assignment1.model.di

import com.example.assignment1.model.repository.auth.AuthRepository
import com.example.assignment1.model.repository.auth.AuthRepositoryImpl
import com.example.assignment1.model.repository.poll.FirestorePollRepository
import com.example.assignment1.model.repository.poll.FirestorePollRepositoryImpl
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides @Singleton
    fun provideFirestore(): FirebaseFirestore = Firebase.firestore

    @Provides @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = Firebase.auth

    @Provides @Singleton
    fun provideAuthRepository(firebaseAuth: FirebaseAuth): AuthRepository {
        return AuthRepositoryImpl(firebaseAuth)
    }

    @Provides @Singleton
    fun provideFirestorePollRepository(firestore: FirebaseFirestore): FirestorePollRepository {
        return FirestorePollRepositoryImpl(firestore)
    }
}