package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var waterings = 0
    private val tomatoes = mutableListOf<Tomato>()

    fun water(can: WateringCan) {
        can.pour()
        waterings++
        if (waterings % 3 == 0) {
            tomatoes.add(Tomato(variety))
        }
    }

    fun peek(): Tomato? = tomatoes.firstOrNull()

    fun harvest(): Tomato = tomatoes.removeFirstOrNull() ?: noTomato()

    private fun noTomato(): Nothing {
        throw NoTomatoException()
    }
}

