package seminar5

data class AttendanceReport(
    val both: Set<Int>,
    val atLeastOne: Set<Int>,
    val exactlyOne: Set<Int>,
)

/**
 * 6. Кто пришёл на тренировки?
 *
 * firstDay и secondDay — отметки по ID за два дня. Участник мог
 * отметиться несколько раз в один день: в результатах его ID нужен один раз.
 * Верни три множества: пришли в оба дня (both), хотя бы в один день
 * (atLeastOne), ровно в один из двух дней (exactlyOne). Порядок ID не важен.
 * Вход не меняй. На вход подойдёт любой Iterable<Int>, не только список.
 *
 * Пример: [17, 29, 17] и [29, 42]. both = {29}, atLeastOne = {17, 29, 42},
 * exactlyOne = {17, 42}. Каждое множество может быть пустым.
 */
fun attendanceReport(firstDay: Iterable<Int>, secondDay: Iterable<Int>): AttendanceReport {
    val both = firstDay.toSet() intersect  secondDay.toSet()
    val atLeastOne = firstDay.toSet() union secondDay.toSet()
    val exactlyOne = atLeastOne subtract both

    return AttendanceReport(both, atLeastOne, exactlyOne)
}
