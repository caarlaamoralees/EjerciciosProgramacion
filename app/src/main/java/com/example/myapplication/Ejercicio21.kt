package com.example.myapplication

private var nums = arrayListOf(1, 2, 3, 4)

fun main() {
    var revsersedArray = ArrayList<Int>()
    var count = 3

    // se recorre el array desde el final hacia el inicio
    while (count >= 0) {
        revsersedArray.add(nums[count])
        count--
    }

    println(revsersedArray)
}