package com.example.myapplication

fun main() {
    // entradas por teclado de los numeros
    print("introducw el primer numero: ")
    val num1 = readLine()!!.toInt()

    print("introduce el segundo numero: ")
    val num2 = readLine()!!.toInt()

    print("introduce el tercer numero: ")
    val num3 = readLine()!!.toInt()
    

    // calcular cual de los tres es el numero mayor
    if (num1 > num2 && num1 > num3) {
        println("El numero mayor es el numero 1: " + num1);
    } else if (num2 > num1 && num2 > num3) {
        println("En numero mayor es el numero 2: " + num2);
    } else {
        println("El numero mayor es el numero 3: " + num3);
    }//else

}