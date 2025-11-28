package com.example.ApiMobile.model

import jakarta.persistence.*

@Entity
@Table(name = "users")
data class User(
    @Id
    val email: String, // El email es la llave primaria, igual que en tu Android

    val fullName: String,
    val phone: String?,
    val pass: String, // En un entorno real, esto debería estar encriptado
    @Column(columnDefinition = "TEXT")
    val photoBase64: String? = null,

    // Relación: Un usuario tiene muchas mascotas
    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var pets: List<Pet> = emptyList()
)