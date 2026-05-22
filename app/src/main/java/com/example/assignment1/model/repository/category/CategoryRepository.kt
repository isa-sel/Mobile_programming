package com.example.assignment1.model.repository.category

import com.example.assignment1.model.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

interface CategoryRepository {
    suspend fun insertCategory(category: CategoryEntity): Long
    suspend fun insertCategories(categories: List<CategoryEntity>)
    suspend fun updateCategory(category: CategoryEntity)
    suspend fun deleteCategory(category: CategoryEntity)
    fun getAllCategories(): Flow<List<CategoryEntity>>
    suspend fun getCategoryById(categoryId: Int): CategoryEntity?
    suspend fun getCategoryCount(): Int
}