package com.example.ApiMobile.model

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import jakarta.persistence.*

@Entity
@Table(name = "cart_items")
data class CartItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne
    @JoinColumn(name = "user_email")
    @JsonIgnoreProperties("pets", "pass") // Evitamos bucles y datos sensibles
    val user: User,

    @ManyToOne
    val product: Product,

    var quantity: Int = 1
)