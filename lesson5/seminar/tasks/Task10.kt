package seminar5

/**
 * 10. Из одного журнала в другой (бонус на in и out).
 *
 * Допиши appendEntries. Прочитай все элементы source по порядку
 * и допиши их в конец destination. Не меняй source, не удаляй старое
 * из destination и не выкидывай повторы. Это два разных списка.
 * Проекции в сигнатуре уже даны, менять их не нужно.
 *
 * Пример: source = mutableListOf(9, 7), destination = mutableListOf<Any>("Квиз").
 * После appendEntries<Number>(source, destination) результат в destination:
 * ["Квиз", 9, 7]. Объясни, почему для source тут out, а для destination in.
 */
fun <T> appendEntries(source: MutableList<out T>, destination: MutableList<in T>): Unit {
    for (item in source) {
        destination.add(item)
    }
}
