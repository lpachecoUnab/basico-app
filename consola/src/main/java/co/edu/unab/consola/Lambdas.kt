package co.edu.unab.consola

fun main(){
    val myLambda  = {
        println("code 1")
        println("code 2")
        println("code 3")
        println("code 4")
    }

    val lambda2 : () -> Unit = {
        println("code 1")
        println("code 2")
        println("code 3")
        println("code 4")
    }

    val myLambdaSuma: (Int, Int) -> Int = {
        a, b -> a + b

    }

    myLambda()
    println(myLambdaSuma(5, 9))


    // Funciones de orden superior

}