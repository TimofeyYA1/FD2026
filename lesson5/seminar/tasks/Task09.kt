package seminar5

/**
 * 9. Журнал для любых записей.
 *
 * Допиши один класс для разных типов записей: EventLog<Int> для баллов,
 * EventLog<String> для заметок. У каждого экземпляра своё хранилище,
 * изначально пустое. record добавляет запись в конец, повторы сохраняются.
 * snapshot возвращает список типа List<T> в порядке добавления. Новые записи
 * не меняют уже выданный список. Копировать сами элементы не нужно.
 *
 * Пример: записали 7 и 9, взяли snapshot, записали ещё 7.
 * Первый снимок [7, 9], следующий [7, 9, 7].
 */
class EventLog<T> {
    val records = mutableListOf<T>()
    fun record(value: T): Unit {
        records.add(value)
    }

    fun snapshot(): List<T>  {
        val snapsh = records.toList()
        return snapsh
    }
}
