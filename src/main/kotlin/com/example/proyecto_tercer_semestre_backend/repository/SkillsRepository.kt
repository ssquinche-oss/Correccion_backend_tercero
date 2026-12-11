package com.example.proyecto_tercer_semestre_backend.repository

import com.example.proyecto_tercer_semestre_backend.model.Skills
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface SkillsRepository:JpaRepository<Skills,Int> {
    fun findById(id:Int?):Skills?
    // SkillsRepository
    fun findFirstByDescription(description: String?): Skills?
}