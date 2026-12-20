package homework

class EmptyWateringCanException :
    RuntimeException("Лейка пустая")

class WateringCan(val volume: Int = 2) {

    init {
        require(volume > 0) { "Объём лейки должен быть положительным" }
    }

    private var portions = volume

    fun pour() {
        if (portions == 0) throw EmptyWateringCanException()
        portions--
    }

    fun refill() {
        portions = volume
    }
}
