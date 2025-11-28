package com.example.ApiMobile.repository


import com.example.ApiMobile.model.CartItem
import com.example.ApiMobile.model.User
import org.springframework.data.jpa.repository.JpaRepository

interface CartRepository : JpaRepository<CartItem, Long> {
    fun findByUser(user: User): List<CartItem>
    fun deleteByUser(user: User)
}