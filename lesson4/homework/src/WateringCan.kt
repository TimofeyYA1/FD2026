package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var water: Int = capacity
    init {
        require(capacity > 0)
    }
    fun pour() {
        if(water > 0)
            water--
        else
            throw EmptyWateringCanException()
    }
    fun refill() { water = capacity }
}
