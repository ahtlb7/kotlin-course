package lessons.lesson26.homeworks

import java.io.File
import java.io.FileNotFoundException

// =====================================================
// Задача 1. Создание файла и запись
// =====================================================
fun task1() {
    File("workspace/task1/example.txt").apply {
        parentFile?.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")
        if (exists()) {
            println("Файл существует: ${absolutePath}")
        } else {
            println("Файл не найден")
        }
    }
}

// =====================================================
// Задача 2. Создание директории
// =====================================================
fun task2() {
    File("workspace/task2/testDir").apply {
        mkdirs()
        if (isDirectory) {
            println("Это директория: ${absolutePath}")
        } else {
            println("Это не директория")
        }
    }
}

// =====================================================
// Задача 3. Вложенные директории с resolve()
// =====================================================
fun task3() {
    with(File("workspace/task3/structure")) {
        mkdirs()
        resolve("myDir")
    }.apply {
        mkdir()
        resolve("subDir1").mkdir()
        resolve("subDir2").mkdir()

        val files = list()
        if (files != null && files.contains("subDir1") && files.contains("subDir2")) {
            println("Директории subDir1 и subDir2 успешно созданы в myDir")
        } else {
            println("Ошибка: директории не найдены в ${files?.joinToString()}")
        }
    }
}

// =====================================================
// Задача 4. Создание и рекурсивное удаление
// =====================================================
fun task4() {
    File("workspace/task4/temp").apply {
        mkdirs()
        mapOf(
            "dir1" to true,
            "file1" to false,
            "dir2" to true,
            "file2" to false
        ).forEach { (name, isDirectory) ->
            resolve(name).also {
                if (isDirectory) it.mkdir() else it.createNewFile()
            }
        }
        // Удаляем родительскую папку task4
        parentFile.deleteRecursively()
    }
    if (!File("workspace/task4").exists()) {
        println("Директория workspace/task4 со всем содержимым удалена")
    }
}

// =====================================================
// Задача 5. Запись и чтение ключ=значение
// =====================================================
fun task5() {
    with(File("workspace/task5/config/config.txt")) {
        parentFile.mkdirs()
        createNewFile()

        val params = listOf("name=Kotlin", "version=1.9.0", "type=JVM")
        writeText(params.joinToString("\n"))

        println("Значения из файла:")
        readLines().map { it.split("=").getOrNull(1) ?: "" }
            .forEach { println(it) }
    }
}

// =====================================================
// Задача 6. Обход всех директорий и файлов
// =====================================================
fun task6() {
    File("workspace").apply {
        if (!exists()) return

        val (dirs, files) = walk().partition { it.isDirectory }

        println("\n--- Пути директорий ---")
        dirs.forEach { println(it.absolutePath) }

        println("\n--- Пути файлов ---")
        files.forEach { println(it.absolutePath) }
    }
}

// =====================================================
// Задача 7. Проверка readme.md
// =====================================================
fun task7() {
    val text = "This is a README file."
    File("workspace/task7/docs/readme.md").apply {
        parentFile?.mkdirs()
        if (!exists()) {
            createNewFile()
            writeText(text)
        }
        if (readText() == text) {
            println("Файл readme.md успешно проверен. Текст: $text")
        }
    }
}

// =====================================================
// Задача 8. Копирование с сохранением структуры
// =====================================================
fun task8() {
    File("workspace/task8").deleteRecursively()

    // Создаем исходные файлы
    listOf(
        "workspace/task8/data/1/4/prod/data14.mysql",
        "workspace/task8/data/2/3/prod/data23.mysql",
        "workspace/task8/data/5/2/prod/data52.mysql"
    ).forEach {
        File(it).apply { parentFile?.mkdirs() }.createNewFile()
    }

    val backup = File("workspace/task8/backup").also { it.mkdirs() }
    val dataDir = File("workspace/task8/data")

    dataDir.walk().filter { it.isFile }.forEach {
        val relative = it.relativeTo(dataDir)
        it.copyTo(backup.resolve(relative), overwrite = true)
    }
    println("Копирование завершено. Файлы в бэкапе: ${backup.walk().filter { it.isFile }.count()}")
}


// =====================================================
// Задача повышенной сложности. Шифровальщик
// =====================================================

interface Encryptor {
    fun encrypt(content: String): String
}

class EncryptorImpl(private val shift: Int = 3) : Encryptor {
    override fun encrypt(content: String): String {
        return content.map { (it.code + shift).toChar() }.joinToString("")
    }
}

interface FileProcessor {
    fun findFilesByExtension(extension: String, directory: File): List<File>
    fun encryptFiles(files: List<File>, encryptor: Encryptor)
    fun moveToBackup(files: List<File>, backupDir: File, base: File)
}

class FileProcessorImpl : FileProcessor {
    override fun findFilesByExtension(extension: String, directory: File): List<File> {
        return directory.walk()
            .filter { it.isFile && it.extension == extension }
            .toList()
    }

    override fun encryptFiles(files: List<File>, encryptor: Encryptor) {
        files.forEach { file ->
            val content = file.readText()
            val encrypted = encryptor.encrypt(content)
            file.writeText(encrypted)
        }
    }

    override fun moveToBackup(files: List<File>, backupDir: File, base: File) {
        backupDir.mkdirs()
        files.forEach { file ->
            val relative = file.relativeTo(base)
            val target = backupDir.resolve(relative)
            target.parentFile?.mkdirs()
            file.copyTo(target, overwrite = true)
            file.delete()
        }
    }
}

class EncryptionManager(
    private val processor: FileProcessor,
    private val encryptor: Encryptor
) {
    fun encryptFilesInDirectory(directory: File, backupDir: File, extension: String) {
        val files = processor.findFilesByExtension(extension, directory)
        println("Найдено файлов для шифрования: ${files.size}")

        processor.encryptFiles(files, encryptor)
        processor.moveToBackup(files, backupDir, directory)

        println("Шифрование и перенос в backup завершены.")
    }
}


// =====================================================
// Запуск всех задач
// =====================================================
fun main() {
    println("=== Задача 1 ===")
    task1()

    println("\n=== Задача 2 ===")
    task2()

    println("\n=== Задача 3 ===")
    task3()

    println("\n=== Задача 4 ===")
    task4()

    println("\n=== Задача 5 ===")
    task5()

    println("\n=== Задача 6 ===")
    task6()

    println("\n=== Задача 7 ===")
    task7()

    println("\n=== Задача 8 ===")
    task8()

    println("\n=== Задача повышенной сложности: Шифровальщик ===")
    // Создаем тестовые файлы для шифрования
    val testDir = File("workspace/encryption/test")
    testDir.mkdirs()
    File(testDir, "secret.txt").writeText("Hello World")
    File(testDir, "notes.txt").writeText("Kotlin is awesome")

    val manager = EncryptionManager(FileProcessorImpl(), EncryptorImpl(shift = 3))
    val backupDir = File("workspace/encryption/backup")

    manager.encryptFilesInDirectory(testDir, backupDir, "txt")
}