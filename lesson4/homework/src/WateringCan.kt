package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    var newCapacity = capacity
    init { require(newCapacity > 0) { "Объём должен быть положительным" } }
    fun pour(): Unit = if (newCapacity > 0){
        newCapacity -= 1
    } else {
        throw EmptyWateringCanException()
    }
    fun refill() {
        newCapacity = capacity
    }
}
