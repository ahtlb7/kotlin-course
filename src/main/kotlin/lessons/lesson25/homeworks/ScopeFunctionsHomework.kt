package lessons.lesson25.homeworks

import kotlin.random.Random

// =====================================================
// Классы для выполнения заданий
// =====================================================
class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"

    override fun toString(): String {
        return "Employee(name='$name', age=$age, position='$position', email='$email', department='$department')"
    }
}

// =====================================================
// Задание 1. Функция высшего порядка timeTracker
// =====================================================
fun timeTracker(action: () -> Any): Long {
    val start = System.currentTimeMillis()
    action() // Выполняем переданную функцию
    return System.currentTimeMillis() - start
}

// =====================================================
// Задание 3. Функция для красивого вывода Person (через with)
// =====================================================
fun printPerson(person: Person) {
    with(person) {
        println("""
            --- Данные пользователя ---
            Имя: $name
            Возраст: $age
            Почта: $email
            ---------------------------
        """.trimIndent())
    }
}

// =====================================================
// Задание 6. Безопасное преобразование через let (расширение Person?)
// =====================================================
fun Person?.toEmployee(position: String, depart: String): Employee? {
    return this?.let { person ->
        Employee(person.name, person.age, position).apply {
            email = person.email
            department = depart
        }
    }
}

// =====================================================
// ГЛАВНАЯ ФУНКЦИЯ (Запуск и проверка)
// =====================================================
fun main() {
    println("=== Задание 1: timeTracker ===")
    val myFunction = {
        val list = List(5_000_000) { (0..10000).random() }
        list.sorted()
    }
    val timeSpent = timeTracker(myFunction)
    println("Время выполнения ресурсоемкой функции: $timeSpent мс.\n")

    println("=== Задание 2: apply для Employee ===")
    val employee1 = Employee("Ivan", 23, "QA Engineer").apply {
        email = "ivan@example.com"
        department = "Quality Assurance"
    }
    println("Создан объект: $employee1\n")

    println("=== Задание 3: also и with ===")
    val person1 = Person("Anna", 26).also {
        it.email = "anna@example.com"
        printPerson(it)
    }

    println("\n=== Задание 4: with для преобразования ===")
    val person2 = Person("Andrew", 32).apply {
        email = "andrew@example.com"
    }
    val employee2 = with(person2) {
        Employee(name, age, "Frontend Developer").also {
            it.email = email
            it.department = "Web Development"
        }
    }
    println("Создан через with: $employee2\n")

    println("=== Задание 5: run для преобразования ===")
    val employee3 = person2.run {
        Employee(name, age, "Backend Developer").also {
            it.email = email
            it.department = "Server Side"
        }
    }
    println("Создан через run: $employee3\n")

    println("=== Задание 6: let для безопасного преобразования ===")
    val nullPerson: Person? = null
    val validPerson: Person? = Person("Maria", 28).apply { email = "maria@example.com" }

    val employeeFromNull = nullPerson.toEmployee("Manager", "Sales")
    println("Из null: $employeeFromNull") // Выведет null

    val employeeFromValid = validPerson.toEmployee("Manager", "Sales")
    println("Из валидного Person: $employeeFromValid")
}