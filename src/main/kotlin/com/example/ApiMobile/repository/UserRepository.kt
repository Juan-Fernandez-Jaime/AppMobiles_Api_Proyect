package com.example.ApiMobile.repository


import com.example.ApiMobile.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, String> {
    // Spring crea automáticamente la consulta basada en el nombre de la función
    fun findByEmailAndPass(email: String, pass: String): User?
    fun existsByEmail(email: String): Boolean
}