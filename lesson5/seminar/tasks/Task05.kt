package seminar5

/**
 * 5. Первый и последний.
 *
 * Напиши одну функцию для списка любого типа T. Для пустого списка верни
 * пустой список, для одного элемента — список из одного элемента.
 * Иначе верни первый и последний именно в таком порядке, даже если они
 * равны. Если на краю стоит null, сохрани его. Исходный список не меняй.
 *
 * Примеры: ["Ира"] даёт ["Ира"], [7, 9, 7] даёт [7, 7], [] даёт [].
 */
fun <T> firstAndLast(items: List<T>): List<T> {
    val result = mutableListOf<T>()
    if (items.isEmpty()) return result
    if (items.size == 1) {
        result.addAll(items)
    } else {
        result.add(items[0])
        result.add(items.last())
    }
    return result
}
