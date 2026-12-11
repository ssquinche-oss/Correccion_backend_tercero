package com.example.proyecto_tercer_semestre_backend.Dto

import java.util.Date

class DtoProyectoCompleto {
    var title: String?= null
    var estimate: Int? = null
    var description: String?= null
    var estimatedTime: Date?=null
    var workLevel: String?=null
    var typeWork: String?=null
    var Users: DTOUsuarios= DTOUsuarios()
    var Skills: List<DTOSkills>?= null
}

class DTOUsuarios {
    var id: Int? = null
    var fullname: String? = null
    var email: String? = null
    var contact: String? = null
    var idSkill: Int? = null
    var status: String? = null
    var idProject: Int? = null
}

class DTOSkills {
    var id: Int?= null
    var idProject:Int?= null
    var description:String?= null
}