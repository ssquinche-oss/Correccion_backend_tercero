package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.Dto.DtoProyectoCompleto
import com.example.proyecto_tercer_semestre_backend.service.ProjectsServiceCreate
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RestController
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RequestBody


@RestController
@RequestMapping("/reglas")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class ReglasController {
    @Autowired
    lateinit var service: ProjectsServiceCreate

    @PostMapping
    fun create(@RequestBody data: DtoProyectoCompleto): ResponseEntity<String> {
        return ResponseEntity(service.create(data), HttpStatus.CREATED)
    }
}