package com.example.ApiMobile.repository



import com.example.ApiMobile.model.Pet
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PetRepository : JpaRepository<Pet, Long> {
    // No necesitamos métodos extra por ahora
}