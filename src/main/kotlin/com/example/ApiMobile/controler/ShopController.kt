package com.example.ApiMobile.controler

import com.example.ApiMobile.model.*
import com.example.ApiMobile.repository.*
import jakarta.transaction.Transactional
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/shop")
class ShopController(
    private val productRepo: ProductRepository,
    private val cartRepo: CartRepository,
    private val purchaseRepo: PurchaseRepository,
    private val userRepo: UserRepository
) {

    // --- CRUD PRODUCTOS (Para Admin) ---
    @GetMapping("/products")
    fun getAllProducts(): List<Product> = productRepo.findAll()

    @PostMapping("/products")
    fun createProduct(@RequestBody product: Product): Product = productRepo.save(product)

    // --- CARRITO ---
    @PostMapping("/cart/add")
    fun addToCart(@RequestParam userEmail: String, @RequestParam productId: Long): ResponseEntity<Any> {
        val user = userRepo.findById(userEmail).orElse(null) ?: return ResponseEntity.badRequest().body("Usuario no encontrado")
        val product = productRepo.findById(productId).orElse(null) ?: return ResponseEntity.badRequest().body("Producto no encontrado")

        val cartItem = CartItem(user = user, product = product)
        cartRepo.save(cartItem)
        return ResponseEntity.ok("Agregado al carrito")
    }

    @GetMapping("/cart/{email}")
    fun getCart(@PathVariable email: String): ResponseEntity<List<CartItem>> {
        val user = userRepo.findById(email).orElse(null) ?: return ResponseEntity.badRequest().build()
        return ResponseEntity.ok(cartRepo.findByUser(user))
    }

    @DeleteMapping("/cart/{id}")
    fun removeFromCart(@PathVariable id: Long) {
        cartRepo.deleteById(id)
    }

    // --- COMPRAR (CHECKOUT) ---
    @PostMapping("/checkout/{email}")
    @Transactional // Importante para borrar el carrito y crear la compra a la vez
    fun checkout(@PathVariable email: String): ResponseEntity<Any> {
        val user = userRepo.findById(email).orElse(null) ?: return ResponseEntity.badRequest().body("Usuario inválido")
        val cartItems = cartRepo.findByUser(user)

        if (cartItems.isEmpty()) return ResponseEntity.badRequest().body("Carrito vacío")

        val total = cartItems.sumOf { it.product.price * it.quantity }

        // 1. Crear registro de compra
        val purchase = Purchase(userEmail = email, totalAmount = total)
        purchaseRepo.save(purchase)

        // 2. Vaciar carrito
        cartRepo.deleteByUser(user)

        return ResponseEntity.ok(purchase)
    }
}