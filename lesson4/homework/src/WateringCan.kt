package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int = 2) {
    init { require(capacity > 0) }
    var water = capacity
    fun pour(): Unit {
        check(water > 0) {throw EmptyWateringCanException() }
        water--
    }
    fun refill(): Unit{
        water = capacity
    }
}

fun main() {
    val a: WateringCan = WateringCan()
    a.pour()
    a.pour()
    a.pour()
}