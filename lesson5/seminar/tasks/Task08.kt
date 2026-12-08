package seminar5

/**
 * 8. Черновик табло.
 *
 * Возьми из scores отрезок с индекса from включительно до until исключительно.
 * Добавь в черновик все lateScores и верни баллы по возрастанию.
 * Повторы сохраняй. Исходные коллекции не меняй. Перестановка, добавление
 * или удаление значений во входных коллекциях после вызова не меняют черновик.
 * Индексы всегда корректны: 0 <= from <= until <= scores.size.
 * Если from == until, исходный отрезок пуст, но поздние баллы всё равно нужны.
 *
 * Пример: scores = [8, 9, 4, 7], from = 1, until = 3, lateScores = [6, 4].
 * Ответ [4, 4, 6, 9]. Исходные scores и lateScores не меняются.
 */
fun previewScores(scores: List<Int>, from: Int, until: Int, lateScores: Iterable<Int>): List<Int> {
    val superScores = mutableListOf<Int>()
    for (i in from until until) {
        superScores.add(scores[i])
    }
    superScores.addAll(lateScores)
    superScores.sort()
    return superScores
}
