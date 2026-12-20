package com.example.proyecto_tercer_semestre_backend.service

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class RequerimientosService {
    @Autowired
    lateinit var projects: ProjectsService

    @Autowired
    lateinit var users: UsersService

    @Autowired
    lateinit var skills: SkillsService

    fun crearProjectCompleto(projectDTO: ProjectDTO){
        var CreateProject = projects.save()

        return "Proyecto Creado"
    }
}