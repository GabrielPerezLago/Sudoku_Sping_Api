package com.gabriel.sudoku.backend.controllers

import com.gabriel.sudoku.backend.model.PuntuacionModel
import com.gabriel.sudoku.backend.services.PuntuacionService
import org.springframework.web.bind.annotation.*
@RestController
@RequestMapping("/puntuaciones")
@CrossOrigin(origins = ["*"])
class PuntuacionController(private val service: PuntuacionService) {


    @GetMapping("/dificultad")
    fun findByDificultad(@RequestParam("dificultad") dificultad: String): List<PuntuacionModel> {
        return service.findByDificultad(dificultad)
    }

    @PostMapping
    fun createPuntuacion(@RequestBody puntuacion: PuntuacionModel): PuntuacionModel {
        return service.createPuntuacion(puntuacion)
    }
}