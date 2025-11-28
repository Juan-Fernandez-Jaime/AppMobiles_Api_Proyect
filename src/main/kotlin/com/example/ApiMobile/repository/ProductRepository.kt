package com.example.ApiMobile.repository
import com.example.ApiMobile.model.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductRepository : JpaRepository<Product, Long> {
    // ¡NO ESCRIBAS NADA AQUÍ DENTRO!
}