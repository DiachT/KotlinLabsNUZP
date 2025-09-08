fun seed(): String = "Makarenko-Ant"
fun labNumber(): Int = 1
fun main() {
    println("Лабораторна робота №${labNumber()} користувача ${seed()}")

    var kitty = "Васько"
    kitty += " \uD83D\uDC31"
    val age = 7
    println("Кошеня №1 - $kitty віком $age років")

    val catName: String = "Мурзик \uD83D\uDC08"
    val weight: Float = 3.5f
    println("Кошеня №2 - $catName з вагою $weight кг")

    val catName2: String = "Мурзик \uD83D\uDC05"
    val age2: Int = 10
    val weight2: Float = 7.5f
    println("Кошеня №2 - $catName2 віком $age2 з вагою $weight2 кг")
}