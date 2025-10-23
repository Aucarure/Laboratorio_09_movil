package com.tecsup.laboratorio_09.repository

import com.tecsup.laboratorio_09.data.dao.InstructorDao
import com.tecsup.laboratorio_09.data.model.Instructor
import kotlinx.coroutines.flow.Flow

class InstructorRepository(private val dao: InstructorDao) {
    suspend fun insert(instructor: Instructor): Long {
        return dao.insert(instructor)
    }

    suspend fun delete(instructor: Instructor) {
        dao.delete(instructor)
    }

    fun getAll(): Flow<List<Instructor>> = dao.getAllInstructors()
}