package com.example.ApiMobile.controller

import com.example.ApiMobile.model.User
import com.example.ApiMobile.repository.UserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val userRepository: UserRepository) {

    // Obtener datos del usuario
    // Usamos la expresión regular {email:.+} para que Spring no corte el ".cl" o ".com"
    @GetMapping("/{email:.+}")
    fun getUser(@PathVariable email: String): ResponseEntity<User> {
        val user = userRepository.findById(email).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(user)
    }

    // Actualizar foto de perfil
    // Recibe un JSON: { "photo": "base64..." }
    @PutMapping("/{email:.+}/photo")
    fun updatePhoto(@PathVariable email: String, @RequestBody request: Map<String, String>): ResponseEntity<Void> {
        // Buscamos al usuario
        val user = userRepository.findById(email).orElse(null) ?: return ResponseEntity.notFound().build()

        // Extraemos la foto del mapa. Si no viene, devolvemos error.
        val photoBase64 = request["photo"] ?: return ResponseEntity.badRequest().build()

        // Guardamos la nueva foto
        val updatedUser = user.copy(photoBase64 = photoBase64)
        userRepository.save(updatedUser)

        return ResponseEntity.ok().build()
    }
}