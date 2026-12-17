package seminar5

data class Player(val id: Int, val scores: MutableList<Int>)

/**
 * 4. Состав на момент старта.
 *
 * Часть 1. Создай нового игрока с тем же ID и баллами в том же порядке.
 * Список баллов у копии должен быть отдельным: добавление или удаление
 * балла у исходного игрока не меняет копию, и наоборот.
 *
 * Подсказка: достаточно конструктора Player(...). Отдельный изменяемый
 * список можно получить через toMutableList(). Метод copy() не обязателен.
 */
fun copyElement(player: Player): Player {
    val player = Player(player.id, player.scores.toMutableList())
    return player
}


/**
 * Часть 2. Сделай снимок списка любого типа T. Для каждого элемента
 * один раз вызови переданную функцию copyElement и положи её результат
 * в новый список. Не меняй исходный список; сохрани порядок и повторы.
 * Для пустого списка верни пустой и не вызывай copyElement.
 *
 * Подсказка: достаточно нового списка и обычного цикла for.
 * Пример: игрок 17 набрал [7, 9]. Сделали снимок с правилом из части 1.
 * Потом игроку добавили 10, а исходный состав очистили. В снимке
 * по-прежнему игрок 17 с баллами [7, 9].
 */
fun <T> snapshotList(list: List<T>, copyElement: (T) -> T): List<T> {
    val result = mutableListOf<T>()
    if (list.isEmpty()) {
        return result
    } else {
        for (item in list) {
            result.add(copyElement(item))
        }
    }
    return result
}
