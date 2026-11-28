package co.edu.unab.consola

import kotlin.random.Random
import kotlin.random.nextInt

fun main(){
    println("*****  Kotlin **")

    // Val una vez asignado el valor no se puede modificar
    // var hace las veces de variable

    val age = Random.nextInt(10, 55)
    val name = "Larry Pacheco"
    val height = 1.86
    val isLogin = true


    // Listas mutables e inmutables

    val productName = listOf("PC", "TECLADO")
    val productPrice = listOf(10000, 20000)

    val hobbies = mutableListOf("Programar", "Leer", "Jugar")


    // Mapas mutables e inmutables
    val userInfo = mutableMapOf(
        "name" to "Larry Pacheco"
    )

    println(infoUserInfo(name, age, height, isLogin))
}

fun infoUserInfo(name: String, age: Int, height: Double, isLogin: Boolean): String {
    var message = "Soy $name y tengo $age años"

    if (age >= 18){
        message += "y soy mayor de edad"
    }else{
        message += "y sot menor de edad"
    }
    return message
}

fun heightDescription(height: Double): String {
    when {
        height < 1.5 -> return ", soy bajo"
        height >= 1.5 -> return ", soy alto"
    }
    return "No tengo estatura"
}