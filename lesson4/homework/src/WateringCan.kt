package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var water : Int = capacity
        private set
    init {
        require(capacity > 0)
    }
    fun pour(): Unit {
        if (water == 0) throw EmptyWateringCanException()
        water--
    }
    fun refill(): Unit {
        water = capacity
    }
}
