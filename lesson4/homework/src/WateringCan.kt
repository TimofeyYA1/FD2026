package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init {
        require(capacity > 0)
    }
    private var capacity1 = capacity
    fun pour() {
        if (capacity1 == 0) throw EmptyWateringCanException()
        capacity1--
    }

    fun refill() {
        capacity1 = capacity
    }
}
