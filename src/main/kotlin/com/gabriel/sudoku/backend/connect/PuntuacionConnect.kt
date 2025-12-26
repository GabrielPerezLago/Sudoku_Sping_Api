package com.gabriel.sudoku.backend.connect

import com.gabriel.sudoku.backend.model.PuntuacionModel
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface PuntuacionConnect: MongoRepository<PuntuacionModel, String> {
    fun findByDificultad(dif: String): List<PuntuacionModel>
}