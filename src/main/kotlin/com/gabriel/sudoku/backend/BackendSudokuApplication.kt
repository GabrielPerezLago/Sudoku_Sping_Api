package com.gabriel.sudoku.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class BackendSudokuApplication

fun main(args: Array<String>) {
    runApplication<BackendSudokuApplication>(*args)
}
