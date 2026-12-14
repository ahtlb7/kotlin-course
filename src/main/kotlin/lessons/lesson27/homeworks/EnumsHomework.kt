package lessons.lesson27.homeworks

// =====================================================
// Задание 1. Перечисления (Enum)
// =====================================================

enum class TestStatus {
    PASSED, BROKEN, FAILED
}

enum class RealEstateType(val value: String) {
    ROOM("Комната"),
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    TOWNHOUSE("Таунхаус"),
    GARAGE("Гараж"),
    NON_RESIDENTIAL("Нежилое помещение")
}

enum class Planet(
    val distanceAu: Double, // расстояние до Солнца в а.е.
    val massKg: Double      // масса в кг
) {
    MERCURY(0.39, 3.30e23),
    VENUS(0.72, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.20, 8.68e25),
    NEPTUNE(30.05, 1.02e26)
}

// =====================================================
// Задание 2. Сортировка типов недвижимости по длине имени enum
// =====================================================
fun printRealEstateTypesSortedByNameLength() {
    RealEstateType.entries
        .sortedBy { it.name.length }
        .forEach { println(it.value) }
}

// =====================================================
// Задание 3. Функция-тест, возвращающая статус
// =====================================================
fun runTest(action: () -> Unit): TestStatus {
    return try {
        action()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Throwable) {
        TestStatus.BROKEN
    }
}

// =====================================================
// Задание 4. Поиск планеты по фильтру
// =====================================================
fun findPlanet(filter: (Planet) -> Boolean): Planet {
    return Planet.entries
        .firstOrNull(filter)
        ?: throw RuntimeException("Подходящей планеты не найдено")
}


// =====================================================
// Дополнительное задание 1. Светофор
// =====================================================
enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000),
    YELLOW(Colors.YELLOW_COLOR, 2000),
    GREEN(Colors.GREEN_COLOR, 3000, 4)
}

fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value)
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

// Бесконечный цикл светофора (вызывать осторожно, остановить кнопкой Stop в IDEA)
fun startTrafficLight() {
    while (true) {
        // Красный
        showSignal(TrafficLightSignal.RED)
        clear()

        // Жёлтый
        showSignal(TrafficLightSignal.YELLOW)
        clear()

        // Зелёный
        val green = TrafficLightSignal.GREEN
        showSignal(green)
        clear()

        // Мигающий зелёный
        val blinks = green.blinkTimes ?: 0
        repeat(blinks) {
            showSignal(green, 300)
            clear()
        }
    }
}


// =====================================================
// Дополнительное задание 2. Кофемашина
// =====================================================
enum class CoffeeType(
    val cost: Double,
    val coffeeBase: String,
    val recommendedSugar: Int,
    val hasMilk: Boolean = false
) {
    ESPRESSO(2.50, "Espresso", 0),
    LATTE(3.00, "Latte", 2, true),
    CAPPUCCINO(2.75, "Cappuccino", 1, true),
    AMERICANO(2.25, "Americano", 0),
    NESCAFE_CLASSIC(1.50, "Nescafe Classic", 1); // Добавлено для QA

    fun description() =
        "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
}

enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    GAME_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA;

    // Доработка enum: метод возвращает рекомендуемый кофе
    fun getRecommendedCoffee(): CoffeeType {
        return when (this) {
            CTO, TEAM_LEAD -> CoffeeType.ESPRESSO
            UX_UI, GAME_DEV -> CoffeeType.LATTE
            PM, CRM -> CoffeeType.CAPPUCCINO
            BACKEND_DEV, SYSADMIN -> CoffeeType.AMERICANO
            QA -> CoffeeType.NESCAFE_CLASSIC
        }
    }
}


// =====================================================
// Проверка работы
// =====================================================
fun main() {
    println("=== Задание 2: Недвижимость по длине имени ===")
    printRealEstateTypesSortedByNameLength()

    println("\n=== Задание 3: Тесты ===")
    println("PASSED: " + runTest { println("Всё ок") })
    println("FAILED: " + runTest { throw AssertionError("Ошибка ассерта") }) // Исправлено: явный выброс AssertionError
    println("BROKEN: " + runTest { throw IllegalStateException("Сломалось") })

    println("\n=== Задание 4: Поиск планеты ===")
    val gasGiant = findPlanet { it.distanceAu > 5.0 }
    println("Первая планета дальше 5 а.е.: ${gasGiant.name}")

    try {
        findPlanet { it.massKg < 1.0 }
    } catch (e: RuntimeException) {
        println("Ожидаемое исключение: ${e.message}")
    }

    println("\n=== Доп. задание 2: Кофемашина ===")
    CharacterTypes.entries.forEach { role ->
        val coffee = role.getRecommendedCoffee()
        println("${role.name} -> ${coffee.coffeeBase} (${coffee.description()})")
    }

    println("\n=== Доп. задание 1: Светофор ===")
    // Для запуска бесконечного светофора раскомментируй строку ниже и останови вручную кнопкой Stop:
    // startTrafficLight()

    // Демонстрация одного цикла светофора:
    showSignal(TrafficLightSignal.RED, 500); clear()
    showSignal(TrafficLightSignal.YELLOW, 500); clear()
    showSignal(TrafficLightSignal.GREEN, 500); clear()
    repeat(TrafficLightSignal.GREEN.blinkTimes ?: 0) {
        showSignal(TrafficLightSignal.GREEN, 300); clear()
    }
    println("\nДемонстрация одного цикла светофора завершена.")
}