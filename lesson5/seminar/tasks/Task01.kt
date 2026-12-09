package seminar5

/**
 * 1. Участник ушёл из очереди.
 *
 * Удали элемент по индексу из исходного списка queue и верни ID удалённого
 * участника. Первый индекс: 0. Последний: queue.size - 1.
 * Если index < 0 или index >= queue.size, верни null и не меняй список.
 * Готовый removeAt использовать можно.
 *
 * Пример: очередь [10, 20, 1, 30], индекс 1. Вернётся 20,
 * а в очереди останется [10, 1, 30]. Участник с ID 1 не удаляется.
 */

fun removeAtOrNull(queue: MutableList<Int>, index: Int): Int? {
    if (index < 0 || index >= queue.size) return null
    val ans = queue[index]
    queue.removeAt(index)
    return ans
}
