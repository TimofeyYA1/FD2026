package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    private var waterLeft: Int = capacity

    init {
        require(capacity > 0)
    }

    fun pour() {
        if (waterLeft <= 0) {
            throw EmptyWateringCanException()
        }
        waterLeft--
    }

    fun refill() {
        waterLeft = capacity
    }
}

