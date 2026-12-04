package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    val tomatoes = mutableListOf<Tomato>()
    var poured = 0
    fun water(can: WateringCan): Unit {
        can.pour()
        poured++
        if (poured >= 3) {
            poured = 0
            tomatoes.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = tomatoes.firstOrNull()
    fun harvest(): Tomato = tomatoes.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing = throw NoTomatoException()
}
