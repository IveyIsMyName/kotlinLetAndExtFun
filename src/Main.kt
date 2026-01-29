fun main() {
    val text: String? = "Hello"

    text?.let {
        it.printLength()
    }

    //-----------------------------------//

    val box = Box().apply {
        width = 10
        height = 5
    }.also {
        println("Объект создан")
    }

    val area = box.area()
    println("Площадь: $area")
}

fun String.printLength() {
    println("Длина строки: ${this.length}")
}

fun Box.area(): Int {
    return width * width
}