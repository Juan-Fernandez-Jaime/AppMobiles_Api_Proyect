package com.example.ApiMobile.config

import com.example.ApiMobile.model.Product
// import com.example.ApiMobile.model.User // <-- Ya no necesitas importar User ni UserRepository
import com.example.ApiMobile.repository.ProductRepository
// import com.example.ApiMobile.repository.UserRepository // <-- Borrar import
import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component

@Component
class DataSeeder(
    private val productRepository: ProductRepository
    // private val userRepository: UserRepository // <-- Borrar inyección
) : CommandLineRunner {

    override fun run(vararg args: String) {
        // 1. Crear Productos si no existen (ESTO SÍ LO DEJAMOS)
        if (productRepository.count() == 0L) {
            val products = listOf(
                Product(name = "Collar GPS", description = "Rastreador.", price = 29990),
                Product(name = "Cama Ortopédica", description = "Descanso total.", price = 45000),
                Product(name = "Dispensador WiFi", description = "Alimenta a distancia.", price = 60000),
                Product(name = "Pelota Inteligente", description = "Juguete interactivo.", price = 15990),
                Product(name = "Shampoo Avena", description = "Hipoalergénico.", price = 8500)
            )
            productRepository.saveAll(products)
            println("✅ Productos cargados")
        }
    }
}