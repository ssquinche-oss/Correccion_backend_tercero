package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.Dto.ProjectDTO
import com.example.proyecto_tercer_semestre_backend.Dto.SkillDTO
import com.example.proyecto_tercer_semestre_backend.Dto.UsersDTO
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import com.example.proyecto_tercer_semestre_backend.Dto.PageResponse
import com.example.proyecto_tercer_semestre_backend.model.Project
import org.springframework.data.domain.Pageable

@Service
class ProjectSkillsService {
    @Autowired
    lateinit var projectRepository: ProjectRepository

    @Autowired
    lateinit var skillsRepository: SkillsRepository

    @Autowired
    lateinit var usersRepository: UsersRepository

    fun getAllProjectsWithSkills(): List<ProjectDTO> = projectRepository.findAll().map { toDto(it) }

    fun getProjectsPage(pageable: Pageable): PageResponse<ProjectDTO> {
        val page = projectRepository.findAll(pageable).map { toDto(it) }
        return PageResponse(
            content = page.content,
            page = page.number,
            size = page.size,
            totalElements = page.totalElements,
            totalPages = page.totalPages,
            first = page.isFirst,
            last = page.isLast
        )
    }

    private fun toDto(project: Project): ProjectDTO {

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

        return ProjectDTO(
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
