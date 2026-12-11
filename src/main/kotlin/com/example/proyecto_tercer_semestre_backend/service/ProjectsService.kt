package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.Dto.DtoProyectoCompleto
import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.lang.Exception
import org.springframework.data.repository.findByIdOrNull

@Service
class ProjectsService {
    @Autowired
    lateinit var projectRepository: ProjectRepository

    fun list() :List<Project>{
        return projectRepository.findAll()
    }

    fun getById(id: Int): Project? {
        return projectRepository.findByIdOrNull(id)
    }

    fun save (project: Project):Project{
        return projectRepository.save(project)
    }
    fun update(project: Project): Project {
        try {
            projectRepository.findById(project.id)
                ?:throw  Exception("id no existe")
            return projectRepository.save(project)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }

    fun updateData (project: Project): Project {
        try {
            val response= projectRepository.findById(project.id)
                ?:throw Exception("ID no existe")
            response.apply {
                title = project.title
            }
            return projectRepository.save(response)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }

    fun remove (id: Int){
        try {
            if (!projectRepository.existsById(id)) throw Exception("id no existe")
            projectRepository.deleteById(id)
        }
        catch (ex: DataIntegrityViolationException){
            throw ResponseStatusException(HttpStatus.CONFLICT,"el proyecto tiene usuarios asociados")
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }
}