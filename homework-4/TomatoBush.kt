package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var successfulWaterings = 0
    private val tomatoes = mutableListOf<Tomato>()

    fun water(can: WateringCan): Unit {
        can.pour()
        successfulWaterings++

        if (successfulWaterings % 3 == 0) {
            tomatoes.add(Tomato(variety))
        }
    }

    fun peek(): Tomato? = tomatoes.firstOrNull()

    fun harvest(): Tomato = tomatoes.removeFirstOrNull() ?: noTomato()

    private fun noTomato(): Nothing = throw NoTomatoException()
}