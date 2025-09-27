package com.example.myapplication

fun multiplicarMatrices(matrixA: Array<IntArray>, matrixB: Array<IntArray>): Array<IntArray>? {
    val filasA = matrixA.size
    val columnasA = matrixA[0].size
    val filasB = matrixB.size
    val columnasB = matrixB[0].size

    if (columnasA != filasB) return null

    // cada fila de A se multiplica por cada columna de B
    return Array(filasA) { i ->
        IntArray(columnasB) { j ->
            (0 until columnasA).sumOf { k -> matrixA[i][k] * matrixB[k][j] }
        }
    }
}

fun main() {
    val a = arrayOf(
        intArrayOf(3, -2, 5),
        intArrayOf(3, 0, 4)
    )
    val b = arrayOf(
        intArrayOf(2, 3),
        intArrayOf(-9, 0),
        intArrayOf(0, 4)
    )
    val producto = multiplicarMatrices(a, b)
    if (producto != null) {
        producto.forEach { fila ->
            println(fila.joinToString(" "))
        }
    } else {
        println("las matrices no se pueden multiplicar")
    }
}