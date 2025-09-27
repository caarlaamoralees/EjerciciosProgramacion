package com.example.myapplication

// lista de numeros
private var nums = arrayListOf(1, 2, 3, 4, 5)

fun main() {
    // variable para la suma
    var suma = 0

    // recorre cada numero y lo suma
    for (num in nums) {
        suma += num
    }

    // imprime el total
    println(suma)  // 15
}