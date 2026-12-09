package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var waterings: Int=0
    private val riTo: MutableList<Tomato> = mutableListOf()
    fun water(can: WateringCan) {
        can.pour()
        waterings++
        if(waterings%3==0){
            riTo.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? = riTo.firstOrNull()
    fun harvest(): Tomato =
        riTo.removeFirstOrNull() ?: noTomato()

    private fun noTomato(): Nothing = throw NoTomatoException()
}

