package lessons.lesson24.homeworks

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

// Задачи 1-5
fun hw1(arg: Boolean, fnc: (String) -> Unit): Int {
    if (arg) fnc("Вызов функции из hw1")
    return 42
}

fun Int.hw2(fnc: Int.(String) -> List<String>): List<String> {
    return this.fnc("test")
}

fun <T, R> T.hw3(fnc: T.() -> R): R {
    return this.fnc()
}

fun hw4(arg: String): () -> String {
    return { arg }
}

fun <T> T.hw5(): (String) -> T {
    return { this }
}

// Задание 6
fun String.colorizeWords(coloringRule: (String) -> String) {
    val result = this.split(" ").joinToString(" ") { word ->
        coloringRule(word)
    }
    println(result)
}

fun main() {
    val longText = "Функции высшего порядка нужны для создания программ которые легко адаптировать под различные задачи без необходимости изменения их исходного кода. Они позволяют повторно использовать код и создавать абстракции."

    val colors = listOf(Colors.RED, Colors.BLUE, Colors.GREEN, Colors.PURPLE, Colors.YELLOW, Colors.CYAN)

    println("--- Правило 1: Цвет зависит от характеристик слова ---")
    val rule1: (String) -> String = { word ->
        val color = when {
            word.firstOrNull()?.isUpperCase() == true -> Colors.YELLOW
            word.length < 3 -> Colors.BLUE
            word.length > 6 -> Colors.GREEN
            word.length % 2 == 0 -> Colors.RED
            else -> Colors.PURPLE
        }
        word.colorize(color)
    }
    longText.colorizeWords(rule1)

    println("\n--- Правило 2: По очереди из списка (циклический инкремент) ---")
    var counter2 = 0
    val rule2: (String) -> String = { word ->
        val color = colors[counter2]
        counter2 = (counter2 + 1) % colors.size
        word.colorize(color)
    }
    longText.colorizeWords(rule2)

    println("\n--- Правило 3: Туда-сюда (пинг-понг) через замену функции счётчика ---")
    var counter3 = 0

    // ВАЖНО: Сначала объявляем ВСЕ переменные, потом присваиваем им значения
    var stepAction: (() -> Unit)? = null
    var incrementAction: (() -> Unit)? = null
    var decrementAction: (() -> Unit)? = null

    incrementAction = {
        counter3++
        if (counter3 >= colors.size - 1) {
            stepAction = decrementAction
        }
    }

    decrementAction = {
        counter3--
        if (counter3 <= 0) {
            counter3 = 0
            stepAction = incrementAction
        }
    }

    stepAction = incrementAction

    val rule3: (String) -> String = { word ->
        val color = colors[counter3]
        stepAction?.invoke()
        word.colorize(color)
    }

    longText.colorizeWords(rule3)
}