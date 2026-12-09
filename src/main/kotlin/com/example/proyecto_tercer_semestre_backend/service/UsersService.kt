package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.lang.Exception
@Service
class UsersService {
    @Autowired
    lateinit var usersRepository: UsersRepository
    fun list() :List<Users>{
        return usersRepository.findAll()
    }

    fun getById(id: Int): Users? {
        return usersRepository.buscarUsusario(id)
    }

    fun save (users: Users): Users {
        return usersRepository.save(users)
    }

    fun update(users: Users): Users {
        try {
            usersRepository.findById(users.id)
                ?:throw  Exception("id no existe")
            return usersRepository.save(users)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }
    fun updateData (users: Users): Users
    {
        try {
            val response= usersRepository.findById(users.id)
                ?:throw Exception("ID no existe")
            response.apply {
                fullname = users.fullname
            }
            return usersRepository.save(response)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
    }

    fun remove (id: Int){
        try {
            usersRepository.findById(id)
                ?:throw  Exception("id no existe")
            usersRepository.deleteById(id)
        }
        catch (ex: Exception){
            throw ResponseStatusException(HttpStatus.NOT_FOUND,ex.message)
        }
        return
    }

}