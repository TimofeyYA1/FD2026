package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    private var cap: Int = capacity
    init {require(capacity>0)}
    fun pour(): Unit{
        if (cap==0){
            throw EmptyWateringCanException()
        }
        cap--
    }
    fun refill(): Unit {
        cap = capacity
    }
}
