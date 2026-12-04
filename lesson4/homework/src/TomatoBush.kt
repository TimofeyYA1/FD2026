package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    var tomatoes = mutableListOf<Tomato>()
    var successfulWatering = 0

    fun water(can: WateringCan): Unit {
        can.pour()
        successfulWatering++
        if (successfulWatering == 3) {
            tomatoes.add(Tomato(variety))
            successfulWatering = 0
        }
    }

    fun peek(): Tomato? {
        return tomatoes.firstOrNull()
    }

    fun harvest(): Tomato {
        return tomatoes.removeFirstOrNull() ?: noTomato()
    }
    private fun noTomato(): Nothing = throw NoTomatoException()
}
