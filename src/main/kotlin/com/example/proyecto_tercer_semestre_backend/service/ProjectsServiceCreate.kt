package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.Dto.DtoProyectoCompleto
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.lang.Exception

@Service
class ProjectsServiceCreate {
    @Autowired
    lateinit var project: ProjectRepository

    @Autowired
    lateinit var skills: SkillsRepository

    @Autowired
    lateinit var users: UsersRepository

    fun create (data: DtoProyectoCompleto):String {
        val usuario = users.findById(data.Users.id)
        return "PROYECTO CREADO EXITOSAMENTE"
    }
}