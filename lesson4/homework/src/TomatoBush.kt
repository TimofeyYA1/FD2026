package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var successfulWaterings: Int = 0
    private val ripeTomatoes: MutableList<Tomato> = mutableListOf()

    fun water(can: WateringCan): Unit {
        can.pour()
        successfulWaterings++
        if (successfulWaterings % 3 == 0) {
            ripeTomatoes.add(Tomato(variety))   
        }
    }

    fun peek(): Tomato? = ripeTomatoes.firstOrNull()

    fun harvest(): Tomato = ripeTomatoes.removeFirstOrNull() ?: noTomato()

    private fun noTomato(): Nothing = throw NoTomatoException()
}