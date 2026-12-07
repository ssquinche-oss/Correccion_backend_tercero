package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.Dto.PageResponse
import com.example.proyecto_tercer_semestre_backend.Dto.ProjectDTO
import com.example.proyecto_tercer_semestre_backend.service.ProjectSkillsService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v2/projectSkills")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class ProjectSkillsV2Controller {
    @Autowired
    lateinit var projectSkillService: ProjectSkillsService

    @GetMapping
    fun getProjectsPage(@PageableDefault(size = 5, sort = ["id"]) pageable: Pageable): ResponseEntity<PageResponse<ProjectDTO>> {
        return ResponseEntity.ok(projectSkillService.getProjectsPage(pageable))
    }
}