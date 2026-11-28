package co.edu.unab.consola

fun main(){
    Button(content = {
        Column(content = {
            Text(text = "Guardar")
            Text(text = "Hola mundo")
        })
    })
}

fun Text(text: String){
    println("Texto: $text")
}

fun Column(content: () -> Unit){
    println("BEGIN COLUMN")
    content()
    println("END COLUMN")
}

fun Button(content: ()->Unit){
    println("BEGIN BUTTON")
    content()
    println("END BUTTON")
}