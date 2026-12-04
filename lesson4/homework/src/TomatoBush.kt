package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var waterings = 0
    private val newTomatoes = mutableListOf<Tomato>()
    fun water(can: WateringCan) {
        can.pour()
        waterings ++
        if (waterings == 3) {
            newTomatoes.add(Tomato(variety))
            waterings = 0
        }
    }
    fun peek(): Tomato? = newTomatoes.firstOrNull()
    fun harvest(): Tomato = newTomatoes.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing = throw NoTomatoException()
}
