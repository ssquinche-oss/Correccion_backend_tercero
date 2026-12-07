package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.Dto.ProjectDTO
import com.example.proyecto_tercer_semestre_backend.Dto.SkillDTO
import com.example.proyecto_tercer_semestre_backend.Dto.UsersDTO
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class ProjectSkillsService {
    @Autowired
    lateinit var projectRepository: ProjectRepository

    @Autowired
    lateinit var skillsRepository: SkillsRepository

    @Autowired
    lateinit var usersRepository: UsersRepository

    fun getAllProjectsWithSkills(): List<ProjectDTO> {
        return projectRepository.findAll().map { project ->
            val projectId = project.id!!

            val skills = skillsRepository.findByIdProject(projectId).map {
                SkillDTO(
                    id = it.id,
                    idProject = it.idProject,
                    description = it.description
                )
            }

            val users = usersRepository.findByIdProject(projectId).map {
                UsersDTO(
                    id = it.id,
                    idProject = it.idProject,
                    fullname = it.fullname,
                    email = it.email,
                    contact = it.contact,
                    status = it.status
                )
            }

            ProjectDTO(
                id = project.id,
                title = project.title,
                estimate = project.estimate,
                description = project.description,
                estimatedTime = project.estimatedTime,
                workLevel = project.workLevel,
                typeWork = project.typeWork,
                skills = skills,
                users = users
            )
        }
    }
}