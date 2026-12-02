package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var countSuccess = 0
    private val array = mutableListOf<Tomato>()
    fun water(can: WateringCan) {
        try {
            can.pour()
        } catch (e: EmptyWateringCanException) {
            return
        }
        countSuccess++
        if (countSuccess % 3 == 0) {
            array.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = array.firstOrNull()
    fun harvest(): Tomato = array.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing = throw NoTomatoException()
}
