package com.example.assignment1.model.repository.category

import com.example.assignment1.model.data.local.dao.CategoryDao
import com.example.assignment1.model.data.local.entity.CategoryEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {
    override suspend fun insertCategory(category: CategoryEntity): Long =
        withContext(Dispatchers.IO) { categoryDao.insertCategory(category) }

    override suspend fun insertCategories(categories: List<CategoryEntity>) =
        withContext(Dispatchers.IO) { categoryDao.insertCategories(categories) }

    override suspend fun updateCategory(category: CategoryEntity) =
        withContext(Dispatchers.IO) { categoryDao.updateCategory(category) }

    override suspend fun deleteCategory(category: CategoryEntity) =
        withContext(Dispatchers.IO) { categoryDao.deleteCategory(category) }

    override fun getAllCategories(): Flow<List<CategoryEntity>> = categoryDao.getAllCategories()

    override suspend fun getCategoryById(categoryId: Int): CategoryEntity? =
        withContext(Dispatchers.IO) { categoryDao.getCategoryById(categoryId) }

    override suspend fun getCategoryCount(): Int =
        withContext(Dispatchers.IO) { categoryDao.getCategoryCount() }
}