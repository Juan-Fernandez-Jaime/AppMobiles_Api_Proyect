package com.example.ApiMobile.model


import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "purchases")
data class Purchase(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val userEmail: String,
    val totalAmount: Int,
    val date: LocalDateTime = LocalDateTime.now()
)