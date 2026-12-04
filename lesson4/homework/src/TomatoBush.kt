package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    var cntWatered = 0
    val grown = mutableListOf<Tomato>()
    fun water(can: WateringCan): Unit {
        if (can.available > 0) cntWatered += 1
        can.pour()
        if (cntWatered >= 3) {
            grown.add(Tomato(variety))
            cntWatered = 0
        }
    }
    fun peek(): Tomato? {
        return grown.firstOrNull()
    }
    fun harvest(): Tomato = grown.removeFirstOrNull() ?: noTomato()
    private fun noTomato(): Nothing { throw NoTomatoException() }
}
