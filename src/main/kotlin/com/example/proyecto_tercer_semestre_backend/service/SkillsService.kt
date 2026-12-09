package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.lang.Exception
import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import org.springframework.data.repository.findByIdOrNull

@Service
class SkillsService {
    @Autowired
    lateinit var skillsRepository: SkillsRepository
    fun list(): List<Skills>{
        return skillsRepository.findAll()
    }

    @Autowired
    lateinit var projectRepository: ProjectRepository

    fun save(skills: Skills): Skills {
        val idExiste = skills.idProject != null && projectRepository.existsById(skills.idProject!!)
        if (!idExiste) {
            val nuevo = Project().apply {
                title = "Proyecto automático"
                description = "Creado desde skills"
                estimate = 0
                workLevel = "basico"
                typeWork = "general"
                estimatedTime = java.util.Date()
            }
            val creado = projectRepository.save(nuevo)
            skills.idProject = creado.id
        }
        return skillsRepository.save(skills)
    }

    fun getById(id: Int): Skills? {
        return skillsRepository.findByIdOrNull(id)
    }

    fun update(skills: Skills):Skills {
        try {
            skillsRepository.findById(skills.id)
                ?:throw  Exception("id no existe")
            return skillsRepository.save(skills)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }
    fun updateData (skills: Skills): Skills
    {
        try {
            val response= skillsRepository.findById(skills.id)
                ?:throw Exception("ID no existe")
            response.apply {
                description = skills.description
            }
            return skillsRepository.save(response)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }

    fun remove (id: Int){
        try {
            if (!skillsRepository.existsById(id)) throw Exception("id no existe")
            skillsRepository.deleteById(id)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }

}