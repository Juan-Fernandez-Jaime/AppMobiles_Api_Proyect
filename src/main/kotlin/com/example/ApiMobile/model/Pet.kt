package com.example.ApiMobile.model

import com.fasterxml.jackson.annotation.JsonIgnore
import jakarta.persistence.*

@Entity
@Table(name = "pets")
data class Pet(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val name: String,
    val type: String,

    // NUEVO CAMPO: Foto de la mascota (puede ser null)
    @Column(columnDefinition = "TEXT") // Permite guardar la imagen completa
    val photoBase64: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_email")
    @JsonIgnore
    var user: User? = null
)