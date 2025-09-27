package com.example.myapplication

private var num = intArrayOf(3, 8, 12, 9)

fun bubbleSort(arr: IntArray) {
    val n = arr.size
    // dos bucles anidados para comparar elementos adyacentes
    for (i in 0 until n - 1) {
        for (j in 0 until n - i - 1) {
            // si el elemento actual es mayor que el siguiente se intercambian
            if (arr[j] > arr[j + 1]) {
                val temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
            }
        }
    }
}

fun main() {
    // ordenar elementos del array
    bubbleSort(num)
    for (num in num) {
        println(num)
    }
}