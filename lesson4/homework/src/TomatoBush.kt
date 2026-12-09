package homework

}
class NoTomatoException : Exception("На кусте нет зрелых помидоров")

class TomatoBush(private val variety: String? = null) {

    private var successfulWaterings = 0
    private val ripeTomatoes = mutableListOf<Tomato>()

    fun water(can: WateringCan) {
        if (can.isEmpty) return
        can.pour()
        successfulWaterings++
        if (successfulWaterings % 3 == 0) {
            ripeTomatoes.add(Tomato(variety))
        }
    }

    fun peek(): Tomato? = ripeTomatoes.firstOrNull()

    fun harvest(): Tomato {
        val tomato = ripeTomatoes.firstOrNull() ?: noTomato()
        ripeTomatoes.removeFirstOrNull()
        return tomato
    }

    private fun noTomato(): Nothing = throw NoTomatoException()
}