package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    // Сколько порций воды сейчас в лейке
    private var water: Int

    init {
        // Объём лейки должен быть больше нуля, иначе бросаем IllegalArgumentException
        require(capacity > 0) { "Объём лейки должен быть положительным" }
        // Новая лейка сразу полная
        water = capacity
    }

    fun pour() {
        if (water == 0) {
            throw EmptyWateringCanException()
        }
        water = water - 1
    }

    fun refill() {
        // Наливаем ровно до исходного объёма
        water = capacity
    }
}
