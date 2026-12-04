package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    var waterings = 0
        private set
    val fruits = mutableListOf<Tomato>()
    fun water(can: WateringCan): Unit {
        can.pour()
        waterings++
        if (waterings % 3 == 0){
            fruits.add(Tomato(variety))
        }
    }
    fun peek(): Tomato? {
        if (fruits.isEmpty()) return null
        return fruits[0]
    }
    fun harvest(): Tomato {
        if(fruits.isEmpty()) {
            noTomato()
        }
        return fruits.removeFirst()
    }
    private fun noTomato(): Nothing =
        throw NoTomatoException()
}
