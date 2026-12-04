package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var success = 0
    private val ripeTomatoes = mutableListOf<Tomato>()
    fun water(can: WateringCan){
        can.pour()
        success++
        if (success % 3 == 0) {
            ripeTomatoes.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = ripeTomatoes.firstOrNull()
    fun harvest(): Tomato = ripeTomatoes.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing = throw NoTomatoException()
}
