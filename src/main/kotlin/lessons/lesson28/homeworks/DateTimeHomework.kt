package lessons.lesson28.homeworks

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

// =====================================================
// Задание 6. Приватные эталонные даты для определения поколения
// =====================================================
private val BOOMER_START = LocalDate.of(1946, 1, 1)
private val BOOMER_END = LocalDate.of(1964, 12, 31)
private val ZOOMER_START = LocalDate.of(1997, 1, 1)
private val ZOOMER_END = LocalDate.of(2012, 12, 31)

// Функция-расширение для LocalDate
fun LocalDate.identifyGeneration() {
    when {
        !this.isBefore(BOOMER_START) && !this.isAfter(BOOMER_END) -> println("Бумер")
        !this.isBefore(ZOOMER_START) && !this.isAfter(ZOOMER_END) -> println("Зумер")
        else -> println("Не определено")
    }
}

// =====================================================
// Задание 4. Форматирование Temporal (собственное и ISO)
// =====================================================

// Вариант 1: Собственное форматирование
fun printFormattedCustom(arg: Temporal) {
    val formatted = when (arg) {
        is LocalDate -> arg.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
        is LocalTime -> arg.format(DateTimeFormatter.ofPattern("HH:mm:ss"))
        is LocalDateTime -> arg.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))
        is ZonedDateTime -> arg.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z"))
        is OffsetDateTime -> arg.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss ZZZ"))
        is Instant -> DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss 'UTC'")
            .withZone(ZoneOffset.UTC)
            .format(arg)
        else -> throw IllegalArgumentException("Неизвестный тип данных: ${arg::class.simpleName}")
    }
    println("Custom: $formatted")
}

// Вариант 2: Форматы из коллекции ISO
fun printFormattedISO(arg: Temporal) {
    val formatted = when (arg) {
        is LocalDate -> arg.format(DateTimeFormatter.ISO_LOCAL_DATE)
        is LocalTime -> arg.format(DateTimeFormatter.ISO_LOCAL_TIME)
        is LocalDateTime -> arg.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
        is ZonedDateTime -> arg.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)
        is OffsetDateTime -> arg.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
        is Instant -> DateTimeFormatter.ISO_INSTANT.format(arg)
        else -> throw IllegalArgumentException("Неизвестный тип данных: ${arg::class.simpleName}")
    }
    println("ISO:    $formatted")
}

// =====================================================
// ГЛАВНАЯ ФУНКЦИЯ
// =====================================================
fun main() {
    println("=== Задание 1: Текущая метка времени ===")
    val nowInstant = Instant.now()
    println(nowInstant)

    println("\n=== Задание 2 и 3: День рождения и период ===")
    val birthday = LocalDate.of(1995, 5, 15) // Можешь заменить на свою дату
    println("Дата рождения: $birthday")
    val periodFromBirthday = Period.between(birthday, LocalDate.now())
    println("Количество полных лет: ${periodFromBirthday.years}")

    println("\n=== Задание 4 и 5: Форматирование Temporal ===")
    // Создаём объекты без использования now()
    val sampleDate = LocalDate.of(2024, 10, 1)
    val sampleTime = LocalTime.of(14, 30, 45)
    val sampleLocalDateTime = LocalDateTime.of(sampleDate, sampleTime)
    val sampleZonedDateTime = ZonedDateTime.of(sampleLocalDateTime, ZoneId.of("Europe/Moscow"))
    val sampleOffsetDateTime = OffsetDateTime.of(sampleLocalDateTime, ZoneOffset.of("+03:00"))
    val sampleInstant = Instant.parse("2024-10-01T11:30:45Z")

    val temporals: List<Temporal> = listOf(
        sampleDate,
        sampleTime,
        sampleLocalDateTime,
        sampleZonedDateTime,
        sampleOffsetDateTime,
        sampleInstant
    )

    for (temporal in temporals) {
        println("Тип: ${temporal::class.simpleName}")
        printFormattedCustom(temporal)
        printFormattedISO(temporal)
        println()
    }

    println("=== Задание 6: Определение поколения ===")
    LocalDate.of(1950, 3, 10).identifyGeneration()  // Бумер
    LocalDate.of(1964, 12, 31).identifyGeneration() // Бумер
    LocalDate.of(1997, 1, 1).identifyGeneration()   // Зумер
    LocalDate.of(2012, 10, 20).identifyGeneration() // Зумер
    LocalDate.of(1985, 6, 15).identifyGeneration()  // Не определено
    LocalDate.of(2015, 8, 8).identifyGeneration()   // Не определено

    println("\n=== Задание 7: Разница между високосным и невисокосным годом ===")
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val monthDayFormatter = DateTimeFormatter.ofPattern("MM-dd")

    val plus10In2023 = date2023.plusDays(10)
    val plus10In2024 = date2024.plusDays(10)

    println("2023-02-25 + 10 дней = ${plus10In2023.format(monthDayFormatter)} (полная дата: $plus10In2023)")
    println("2024-02-25 + 10 дней = ${plus10In2024.format(monthDayFormatter)} (полная дата: $plus10In2024)")

    println("""
        Отличие: в 2024 году февраль содержит 29 дней (високосный год), 
        поэтому 25 февраля + 10 дней даёт 6 марта, а в 2023 году — 7 марта.
    """.trimIndent())
}