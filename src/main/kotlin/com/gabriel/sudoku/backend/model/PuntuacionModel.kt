package com.gabriel.sudoku.backend.model

import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "puntuaciones")
data class PuntuacionModel (
    val id: String? = null,
    val nombre: String,
    val dificultad: String,
    val tiempo: String,

)
