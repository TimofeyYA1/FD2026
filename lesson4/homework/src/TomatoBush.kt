package homework

class NoTomatoException :
    RuntimeException("Плодов нет")

class TomatoBush(val variety: String? = null) {

    private var waterings = 0
    private val ripe = mutableListOf<Tomato>()

    fun water(can: WateringCan) {
        can.pour()
        waterings++
        if (waterings % 3 == 0) {
            ripe.add(Tomato(variety))
        }
    }

    fun peek(): Tomato? = ripe.firstOrNull()

    fun harvest(): Tomato {
        val tomato = ripe.removeFirstOrNull()
        if (tomato == null) noTomato()
        return tomato
    }

    private fun noTomato(): Nothing = throw NoTomatoException()
}
