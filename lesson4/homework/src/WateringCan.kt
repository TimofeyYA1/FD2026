package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    private var remaining: Int = capacity
    init {
        require(capacity > 0)
    }

    fun pour(): Unit {
        if (remaining == 0) {
            throw EmptyWateringCanException()
        }
        remaining--
    }

    fun refill(): Unit {
        remaining = capacity
    }
}
