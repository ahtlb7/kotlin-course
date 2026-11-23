package lessons.lesson22.homework

// Вспомогательная функция для переполнения стека
fun a() {
    a()
}

// Задача 10
fun catchable(arg: Any?) {
    try {
        arg!!
        arg as List<*>
        arg[2]
        require(arg[2] is String)
        check((arg[2] as String).toInt() == 3)
    } catch (e: Throwable) {
        val result = when (e) {
            is NullPointerException -> "It is NullPointerException"
            is ClassCastException -> "It is ClassCastException"
            is IndexOutOfBoundsException -> "It is IndexOutOfBoundsException"
            is NumberFormatException -> "It is NumberFormatException"
            is IllegalArgumentException -> "It is IllegalArgumentException"
            is IllegalStateException -> "It is IllegalStateException"
            else -> "It is unknown exception"
        }
        println(result)
        throw e // Пробрасываем исключение дальше, как просили в задании
    }
    println("We have a fantastically good argument!")
}

fun main() {
    println("=== Задачи 1-9 ===")
    // 1
    try {
        null!!
    } catch (e: NullPointerException) {
        println("It is NullPointerException! \uD83C\uDF89")
    }
    // 2
    try {
        listOf("")[1]
    } catch (e: IndexOutOfBoundsException) {
        println("It is IndexOutOfBoundsException! \uD83C\uDF89")
    }
    // 3
    try {
        "" as Int
    } catch (e: ClassCastException) {
        println("It is ClassCastException! \uD83C\uDF89")
    }
    // 4
    try {
        require(false)
    } catch (e: IllegalArgumentException) {
        println("It is IllegalArgumentException! \uD83C\uDF89")
    }
    // 5
    try {
        "".toInt()
    } catch (e: NumberFormatException) {
        println("It is NumberFormatException! \uD83C\uDF89")
    }
    // 6
    try {
        check(false)
    } catch (e: IllegalStateException) {
        println("It is IllegalStateException! \uD83C\uDF89")
    }
    // 7
    try {
        (0..Long.MAX_VALUE).map { Long.MAX_VALUE }
    } catch (e: OutOfMemoryError) {
        println("It is OutOfMemoryError! \uD83C\uDF89")
    }
    // 8
    try {
        a()
    } catch (e: StackOverflowError) {
        println("It is StackOverflowError! \uD83C\uDF89")
    }

    println("\n=== Задача 10 ===")
    try {
        catchable(listOf(1, 2, "3")) // Проверка с идеальным аргументом
        // Можешь раскомментировать другие варианты для проверки:
        // catchable(null)
        // catchable("WTF?")
        // catchable(listOf(""))
        // catchable(listOf(1, 2, 3))
        // catchable(listOf(1, 2, "WTF?"))
    } catch (e: Throwable) {
        // Ловим проброшенное исключение, чтобы программа пошла дальше
    }

    println("\n=== Задача 11 ===")
    try {
        throw MyAssertionError("Алярм!!")
    } catch (e: MyAssertionError) {
        println("Поймано кастомное исключение: ${e.message}")
    }

    println("\n=== Задача 12 ===")
    try {
        // Внутренний try-catch для провокации ошибки
        try {
            listOf("")[1] // Провоцируем IndexOutOfBoundsException
        } catch (e: IndexOutOfBoundsException) {
            println("Произошёл IndexOutOfBoundsException")
            // Выбрасываем наше кастомное исключение
            throw MyRuntimeException(e)
        }
    } catch (customEx: MyRuntimeException) {
        // Внешний try-catch ловит наше кастомное исключение, чтобы программа не упала
        println("Успешно перехвачено кастомное исключение: MyRuntimeException")
        println("Причина: ${customEx.cause?.message}")
    }
}