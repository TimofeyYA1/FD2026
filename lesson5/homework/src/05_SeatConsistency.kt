package homework5

/**
 * 5. Сошлись ли места?
 *
 * limits — исходное число мест по кружкам (неотрицательные числа).
 * assigned — ученик -> кружок. remaining — сколько мест осталось по кружкам.
 * Верни true, если одновременно выполнены все условия:
 * - в limits и remaining ровно те же кружки (порядок не важен);
 * - каждый записанный ученик попал в известный кружок;
 * - для каждого кружка остаток неотрицательный, а число записанных плюс
 *   остаток равно исходному лимиту.
 * Иначе верни false. Входные карты не меняй. Три пустые карты дают true.
 *
 * Пример: в «Роботах» было 2 места, записалась Ира, осталось 1 — true.
 * Если после записи Иры осталось 2 места — false.
 * Подсказка: в assigned.values есть названия кружков с повторами.
 */
fun hasConsistentSeats(
    limits: Map<String, Int>,
    assigned: Map<String, String>,
    remaining: Map<String, Int>,
): Boolean {
    if (limits.keys != remaining.keys) {
        return false
    }

    val count = mutableMapOf<String, Int>()

    for (i in assigned.values) {
        if (i !in limits) {
            return false
        }
        count[i] = count.getOrDefault(i, 0) + 1
    }

    for (i in limits.keys) {
        val left = remaining.getValue(i)

        if (left < 0) {
            return false
        }

        if (count.getOrDefault(i, 0) + left != limits.getValue(i)) {
            return false
        }
    }

    return true
}