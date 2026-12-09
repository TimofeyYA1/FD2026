package homework

}
class EmptyWateringCanException : Exception("Лейка пуста")

class WateringCan(private val capacity: Int = 3) {

    var water: Int = capacity
        private set

    val isEmpty: Boolean
        get() = water <= 0

    fun pour() {
        if (water <= 0) throw EmptyWateringCanException()
        water--
    }

    fun refill() {
        water = capacity
    }
}