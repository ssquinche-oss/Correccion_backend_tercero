package com.example.proyecto_tercer_semestre_backend.Dto

import java.util.Date

data class ProjectDTO(
    val id: Int?,
    val title: String?,
    val estimate: Int?,
    val description: String?,
    val estimatedTime: Date?,
    val workLevel: String?,
    val typeWork: String?,
    val skills: List<SkillDTO>,
    val users: List<UsersDTO>
)

data class SkillDTO(
    val id: Int?,
    val idProject: Int?,
    val description: String?
)

data class UsersDTO(
    val id: Int?,
    val idProject: Int?,
    val fullname: String?,
    val email: String?,
    val contact: String?,
    val status: String?
)

data class PageResponse<T>(
    val content: List<T>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
    val totalPages: Int,
    val first: Boolean,
    val last: Boolean
)