package seminar5

data class Attempt(val playerId: Int, val score: Int)

/**
 * 3. История попыток.
 *
 * Каждая запись Attempt содержит ID игрока (playerId) и его балл (score).
 * Собери карту: ключ — ID игрока, значение — список его баллов в порядке
 * попыток. Одинаковые баллы не пропускай. Порядок ключей не важен.
 * Если попыток нет, верни пустую карту. Исходный список не меняй.
 *
 * Пример: [(17, 7), (29, 8), (17, 7), (17, 3)]
 * превращается в {17=[7, 7, 3], 29=[8]}.
 */

fun groupAttempts(attempts: List<Attempt>): Map<Int, List<Int>> {
    val ans = mutableMapOf<Int, MutableList<Int>>()
    for (i in attempts) {
        ans.getOrPut(i.playerId) { mutableListOf() }.add(i.score)
    }
    return ans
}
