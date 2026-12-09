package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init { require(capacity>0){
        "Объём лейки должен быть положительным: $capacity"
    }
    }
    private var remainingCapacity: Int=capacity
    fun pour() {
        if (remainingCapacity==0){
            throw EmptyWateringCanException()
        }
        remainingCapacity--

    }
    fun refill() {
        remainingCapacity = capacity

    }
}
