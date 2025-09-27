package com.example.myapplication

// array de numeros
private var nums = arrayOf(2, 4)

fun main() {
    // llamar a la funcion para calcular el promedio
    promedioArray()
}

// calcula el promedio de los numeros en el array
fun promedioArray() {
    var sum = 0

    // recorre cada numero y lo suma
    for (num in nums) {
        sum += num
    }

    println(sum / nums.size)
}