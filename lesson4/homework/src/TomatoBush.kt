package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var tomatoes = mutableListOf<Tomato>()
    private var points = 0
    fun water(can: WateringCan) {
        can.pour();points++
        if (points == 3) {
            tomatoes.add(Tomato(variety))
            points = 0
        }
    }

    fun peek(): Tomato? = tomatoes.firstOrNull()

    fun harvest(): Tomato = tomatoes.removeFirstOrNull()?: noTomato()

    private fun noTomato(): Nothing = throw NoTomatoException()
}
