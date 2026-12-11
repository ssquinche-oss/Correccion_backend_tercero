package com.example.proyecto_tercer_semestre_backend.repository

import com.example.proyecto_tercer_semestre_backend.model.Users
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UsersRepository:JpaRepository <Users,Int> {
    fun findById(id:Int?):Users?

    @Query("SELECT u FROM Users u WHERE u.id = :i")
    fun buscarUsusario(@Param("i") i: Int): Users?
    // UsersRepository
    fun findFirstByFullname(fullname: String?): Users?
    fun findByIdSkillIn(ids: List<Int>): List<Users>
}