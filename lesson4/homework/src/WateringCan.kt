package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0) {"IDK что написать :З"}
    }

    private var water: Int = capacity

    fun pour() {
        if (water == 0) throw EmptyWateringCanException()
        water--
    }

    fun refill() {
        water = capacity
    }
}

