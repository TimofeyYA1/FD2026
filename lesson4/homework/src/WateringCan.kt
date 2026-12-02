package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var lin: Int = capacity
        private set
    init { require(capacity > 0) }
    fun pour() {
        if (lin == 0) throw EmptyWateringCanException()
        lin--
    }
    fun refill() {
        lin = capacity
    }
}
