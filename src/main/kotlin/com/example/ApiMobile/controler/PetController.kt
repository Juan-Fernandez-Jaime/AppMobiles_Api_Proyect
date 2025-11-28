package com.example.ApiMobile.controler

import com.example.ApiMobile.model.Pet
import com.example.ApiMobile.repository.PetRepository
import com.example.ApiMobile.repository.UserRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/pets")
class PetController(
    private val petRepository: PetRepository,
    private val userRepository: UserRepository
) {

    // LISTAR MASCOTAS de un usuario
    @GetMapping("/user/{email}")
    fun getPetsByUser(@PathVariable email: String): ResponseEntity<List<Pet>> {
        val user = userRepository.findById(email).orElse(null) ?: return ResponseEntity.badRequest().build()
        return ResponseEntity.ok(user.pets)
    }

    // AGREGAR MASCOTA a un usuario

    @PostMapping("/user/{email}")
    fun addPet(@PathVariable email: String, @RequestBody pet: Pet): ResponseEntity<Pet> {
        val user = userRepository.findById(email).orElse(null) ?: return ResponseEntity.badRequest().build()

        // --- CAMBIO CLAVE AQUÍ ---
        // Forzamos id = null para asegurar que se cree como NUEVA y no intente actualizar
        val newPet = pet.copy(id = null, user = user)

        val savedPet = petRepository.save(newPet)
        return ResponseEntity.ok(savedPet)
    }

    // ACTUALIZAR MASCOTA
    @PutMapping("/{id}")
    fun updatePet(@PathVariable id: Long, @RequestBody updatedPet: Pet): ResponseEntity<Pet> {
        val existingPet = petRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()

        // CORRECCIÓN: Ahora copiamos también la photoBase64
        val petToSave = existingPet.copy(
            name = updatedPet.name,
            type = updatedPet.type,
            photoBase64 = updatedPet.photoBase64 // <--- ¡ESTA LÍNEA FALTABA!
        )

        // Mantenemos el usuario original
        petToSave.user = existingPet.user

        return ResponseEntity.ok(petRepository.save(petToSave))
    }

    // ELIMINAR MASCOTA
    @DeleteMapping("/{id}")
    fun deletePet(@PathVariable id: Long): ResponseEntity<Void> {
        if (!petRepository.existsById(id)) return ResponseEntity.notFound().build()
        petRepository.deleteById(id)
        return ResponseEntity.ok().build()
    }
}