package lessons.lesson23.homeworks

// =====================================================
// Задание 1. Среднее арифметическое чётных чисел
// =====================================================

// Обычная функция
fun averageOfEvens(list: List<Int>): Double {
    require(list.isNotEmpty()) { "Список не должен быть пустым" }
    return list.filter { it % 2 == 0 }.average()
}

// Анонимная функция
val anonAverage = fun(list: List<Int>): Double {
    require(list.isNotEmpty()) { "Список не должен быть пустым" }
    return list.filter { it % 2 == 0 }.average()
}

// Лямбда с указанием типа
val typedLambdaAverage: (List<Int>) -> Double = { list ->
    require(list.isNotEmpty()) { "Список не должен быть пустым" }
    list.filter { it % 2 == 0 }.average()
}

// Лямбда без указания типа
val untypedLambdaAverage = { list: List<Int> ->
    require(list.isNotEmpty()) { "Список не должен быть пустым" }
    list.filter { it % 2 == 0 }.average()
}


// =====================================================
// Задание 2. Сумма цифр большого числа
// =====================================================

// Обычная функция
fun sumOfDigits(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

// Анонимная функция
val anonSumDigits = fun(number: Long): Int {
    require(number > 0) { "Число должно быть больше нуля" }
    return number.toString().sumOf { it.digitToInt() }
}

// Лямбда с указанием типа
val typedLambdaSum: (Long) -> Int = { number ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}

// Лямбда без указания типа
val untypedLambdaSum = { number: Long ->
    require(number > 0) { "Число должно быть больше нуля" }
    number.toString().sumOf { it.digitToInt() }
}


// =====================================================
// Задание 3. Множество дубликатов в списке
// =====================================================

// Обычная функция-расширение
fun List<Int>.findDuplicates(): Set<Int> {
    return groupBy { it }.filter { it.value.size > 1 }.keys
}

// Анонимная функция-расширение
val anonDuplicates = fun List<Int>.(): Set<Int> {
    return groupBy { it }.filter { it.value.size > 1 }.keys
}

// Лямбда-выражение с указанием типа (с контекстом)
val typedLambdaDuplicates: List<Int>.() -> Set<Int> = {
    groupBy { it }.filter { it.value.size > 1 }.keys
}


// =====================================================
// Проверка работы (main)
// =====================================================
fun main() {
    println("=== Задание 1: Среднее арифметическое чётных ===")
    val list1 = listOf(1, 2, 3, 4, 5, 6)
    println("Список: $list1")
    println("Обычная функция: ${averageOfEvens(list1)}")
    println("Анонимная функция: ${anonAverage(list1)}")
    println("Лямбда с типом: ${typedLambdaAverage(list1)}")
    println("Лямбда без типа: ${untypedLambdaAverage(list1)}")

    // Проверка на пустом списке (должно выбросить исключение)
    try {
        val emptyList = listOf<Int>()
        println("Пустой список: ${untypedLambdaAverage(emptyList)}")
    } catch (e: IllegalArgumentException) {
        println("Ошибка пустого списка перехвачена: ${e.message}")
    }

    println("\n=== Задание 2: Сумма цифр числа ===")
    val number = 123456789L
    println("Число: $number")
    println("Обычная функция: ${sumOfDigits(number)}")
    println("Анонимная функция: ${anonSumDigits(number)}")
    println("Лямбда с типом: ${typedLambdaSum(number)}")
    println("Лямбда без типа: ${untypedLambdaSum(number)}")

    // Проверка на отрицательном числе
    try {
        println("Отрицательное число: ${untypedLambdaSum(-5L)}")
    } catch (e: IllegalArgumentException) {
        println("Ошибка отрицательного числа перехвачена: ${e.message}")
    }

    println("\n=== Задание 3: Множество дубликатов ===")
    val listWithDups = listOf(0, 1, 2, 4, 2, 5, 6, 5, 7, 7, 7)
    println("Список: $listWithDups")
    println("Обычная функция: ${listWithDups.findDuplicates()}")
    println("Анонимная функция: ${with(anonDuplicates) { listWithDups.findDuplicates() }}") 
    // Вызов расширения через with, чтобы передать контекст
    println("Лямбда с типом: ${with(typedLambdaDuplicates) { listWithDups.findDuplicates() }}")
    
    val noDups = listOf(1, 2, 3)
    println("Без дубликатов: ${with(typedLambdaDuplicates) { noDups.findDuplicates() }}")
}