package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private val tomatoes = mutableListOf<Tomato>()
    private var poliv = 0
    fun water(can: WateringCan) {
        can.pour()
        poliv += 1
        if (poliv % 3 == 0) {
            tomatoes.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = tomatoes.firstOrNull()
    fun harvest(): Tomato = tomatoes.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing = throw NoTomatoException()
}


