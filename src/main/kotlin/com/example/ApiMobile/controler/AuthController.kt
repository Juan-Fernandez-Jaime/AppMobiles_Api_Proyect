package com.example.ApiMobile.controler


import com.example.ApiMobile.model.User
import com.example.ApiMobile.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(private val userService: UserService) {

    // Endpoint: POST /api/auth/register
    @PostMapping("/register")
    fun register(@RequestBody user: User): ResponseEntity<Any> {
        return try {
            val savedUser = userService.registerUser(user)
            ResponseEntity.ok(savedUser)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().body(mapOf("error" to e.message))
        }
    }

    // Endpoint: POST /api/auth/login
    data class LoginRequest(val email: String, val pass: String)

    @PostMapping("/login")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<Any> {
        val user = userService.login(loginRequest.email, loginRequest.pass)
        return if (user != null) {
            ResponseEntity.ok(user)
        } else {
            ResponseEntity.status(401).body(mapOf("error" to "Credenciales incorrectas"))
        }
    }
}