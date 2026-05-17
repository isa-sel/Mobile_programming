package com.example.assignment1.model.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.assignment1.model.data.local.dao.*
import com.example.assignment1.model.data.local.db.AppDatabase
import com.example.assignment1.model.data.local.util.SeedData
import com.example.assignment1.model.repository.category.CategoryRepository
import com.example.assignment1.model.repository.category.CategoryRepositoryImpl
import com.example.assignment1.model.repository.poll.PollRepository
import com.example.assignment1.model.repository.poll.PollRepositoryImpl
import com.example.assignment1.model.repository.polloption.PollOptionRepository
import com.example.assignment1.model.repository.polloption.PollOptionRepositoryImpl
import com.example.assignment1.model.repository.user.UserRepository
import com.example.assignment1.model.repository.user.UserRepositoryImpl
import com.example.assignment1.model.repository.vote.VoteRepository
import com.example.assignment1.model.repository.vote.VoteRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        var db: AppDatabase? = null
        db = Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "polling_database"
        ).addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(database: SupportSQLiteDatabase) {
                super.onCreate(database)
                CoroutineScope(Dispatchers.IO).launch {
                    db?.let { database ->
                        database.categoryDao().insertCategories(SeedData.categories)
                        database.userDao().insertUser(SeedData.defaultUser)
                        SeedData.samplePolls.forEach { database.pollDao().insertPoll(it) }
                        database.pollOptionDao().insertOptions(SeedData.sampleOptions)
                    }
                }
            }
        }).build()
        return db
    }

    @Provides fun provideUserDao(db: AppDatabase): UserDao = db.userDao()
    @Provides fun provideCategoryDao(db: AppDatabase): CategoryDao = db.categoryDao()
    @Provides fun providePollDao(db: AppDatabase): PollDao = db.pollDao()
    @Provides fun providePollOptionDao(db: AppDatabase): PollOptionDao = db.pollOptionDao()
    @Provides fun provideVoteDao(db: AppDatabase): VoteDao = db.voteDao()

    @Provides
    @Singleton
    fun provideUserRepository(impl: UserRepositoryImpl): UserRepository = impl

    @Provides
    @Singleton
    fun provideCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository = impl

    @Provides
    @Singleton
    fun providePollRepository(impl: PollRepositoryImpl): PollRepository = impl

    @Provides
    @Singleton
    fun providePollOptionRepository(impl: PollOptionRepositoryImpl): PollOptionRepository = impl

    @Provides
    @Singleton
    fun provideVoteRepository(impl: VoteRepositoryImpl): VoteRepository = impl
}