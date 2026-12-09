package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0) { "Объём должен быть положительным" }
    }

    private var portionsLeft: Int = capacity

    fun pour(): Unit {
        if (portionsLeft == 0) throw EmptyWateringCanException()
        portionsLeft--
    }

    fun refill(): Unit {
        portionsLeft = capacity
    }
}