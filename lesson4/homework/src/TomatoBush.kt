package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    private var count: Int = 0
    private var tomatoes: MutableList<Tomato> = mutableListOf()
    fun water(can: WateringCan): Unit {
        can.pour()
        count++
        if (count%3==0){
            tomatoes.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? {
        return tomatoes.firstOrNull()
    }
    fun harvest(): Tomato {
        return tomatoes.removeFirstOrNull() ?: noTomato()
    }
    private fun noTomato(): Nothing {
        throw NoTomatoException()
    }
}
