package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var cap: Int = 0;
    init {
        require(capacity > 0);
        this.cap = capacity;
    }
    fun pour(): Unit {
        if (cap == 0) {
            throw EmptyWateringCanException()
        }
        cap--;
    }
    fun refill(): Unit {
        cap = capacity;
    }
}
