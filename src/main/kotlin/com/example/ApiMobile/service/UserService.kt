package com.example.ApiMobile.service

import com.example.ApiMobile.model.User
import com.example.ApiMobile.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun registerUser(user: User): User {
        // 1. Verificar si el email ya existe
        if (userRepository.existsById(user.email)) {
            throw IllegalArgumentException("El correo ya está registrado")
        }

        // 2. MAGIA AQUÍ: Vinculamos las mascotas al usuario
        // Recorremos la lista de mascotas y les decimos "Tu dueño es este usuario"
        // Además, forzamos el ID a null para evitar errores con el ID 0 de Android
        val petsConDuenio = user.pets.map { pet ->
            pet.copy(id = null, user = user)
        }

        // Reemplazamos la lista original con la lista corregida
        user.pets = petsConDuenio

        // 3. Guardamos todo junto (Usuario + Mascotas vinculadas)
        return userRepository.save(user)
    }

    fun login(email: String, pass: String): User? {
        // Buscamos por credenciales
        // Nota: Asegúrate de tener este método en UserRepository o usar lógica manual
        // Si usas el método estándar de JPA sería findById y checkear pass,
        // o crear un método findByEmailAndPass en el repo.

        // Opción simple usando lo que ya tienes:
        val user = userRepository.findById(email).orElse(null)
        return if (user != null && user.pass == pass) user else null
    }
}