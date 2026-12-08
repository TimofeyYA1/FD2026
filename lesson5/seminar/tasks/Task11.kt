package seminar5

/**
 * Переопредели toString() в StartEntry. Верни номер, точку, пробел и имя.
 * Например, для StartEntry(1, "Ира") верни строку "1. Ира".
 * Сам метод ничего не печатает и не добавляет перевод строки.
 */
data class StartEntry(val number: Int, val name: String) {
    override fun toString(): String = "$number. $name"
}

/**
 * 11. Стартовый список.
 *
 * Перед забегом пришёл черновик списка участников. Некоторые имена пустые,
 * а некоторые записали дважды. Ещё один участник может подойти позднее.
 *
 * 1. Убери пробелы по краям каждого имени и пропусти пустые строки.
 * 2. Оставь только первое появление каждого имени после очистки.
 *    Регистр не меняй: «Ира» и «ира» считаются разными именами.
 * 3. Обработай lateName по тем же правилам. Если имя непустое и его ещё нет
 *    в списке, добавь его в конец.
 * 4. Преврати каждое оставшееся имя в StartEntry: назначь номера от 1
 *    в порядке записи. Исходный список не меняй.
 *
 * Пример: ["  Ира ", " ", "Лев", "Ира"] и lateName = " Ян "
 * дают три записи: (1, "Ира"), (2, "Лев"), (3, "Ян").
 */
fun buildStartList(rawNames: List<String>, lateName: String): List<StartEntry> =
    (rawNames + lateName)
        .map { it.trim() }
        .filter { it.isNotEmpty() }
        .distinct()
        .mapIndexed { index, name -> StartEntry(index + 1, name) }

/**
 * Выведи записи по порядку, по одной на строку. Пройди по списку циклом for
 * и передавай в println сам объект: он использует твой StartEntry.toString().
 * Если записей нет, ничего не печатай.
 */
fun printStartList(entries: List<StartEntry>): Unit {
    for (entry in entries) {
        println(entry)
    }
}

fun main() {
    val names = listOf("  Ира ", " ", "Лев", "Ира")
    val entries = buildStartList(names, lateName = " Ян ")
    printStartList(entries)
}
