package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var available = capacity
    init {
        require(capacity > 0)
    }

    fun pour(): Unit {
        if (available <= 0) throw EmptyWateringCanException()
        --available
    }

    fun refill(): Unit {
        available = capacity
    }
}
