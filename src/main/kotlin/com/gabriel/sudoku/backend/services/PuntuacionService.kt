package com.gabriel.sudoku.backend.services

import com.gabriel.sudoku.backend.connect.PuntuacionConnect
import com.gabriel.sudoku.backend.model.PuntuacionModel
import org.springframework.stereotype.Service

@Service
class PuntuacionService(private val connect: PuntuacionConnect) {
    fun findByDificultad(dificultad: String): List<PuntuacionModel> {
        return connect.findByDificultad(dificultad)
    }
    fun createPuntuacion(puntuacion: PuntuacionModel): PuntuacionModel {
        return connect.save(puntuacion)
    }
}