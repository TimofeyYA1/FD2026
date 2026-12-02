package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0) { "Объём должен быть положительным" }
    }
    private var remaining = capacity
    fun pour() {
        if (remaining==0) {
            throw EmptyWateringCanException()
        }
        remaining -= 1
    }
    fun refill() {
        remaining = capacity
    }
}
