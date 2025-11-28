package com.example.ApiMobile.repository

import com.example.ApiMobile.model.Purchase
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PurchaseRepository : JpaRepository<Purchase, Long> {
    fun findByUserEmail(userEmail: String): List<Purchase>
}