package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    var pol = 0;
    var tomatoes = mutableListOf<Tomato>();
    fun water(can: WateringCan): Unit {
        can.pour()
        this.pol++;
        if (pol == 3){
            tomatoes.add(Tomato(variety));
            pol = 0;
        }
    }
    fun peek(): Tomato? {
        return tomatoes.firstOrNull();
    }
    fun harvest(): Tomato {
        if (tomatoes.isEmpty()){noTomato()};
        return tomatoes.removeFirst();
    }
    private fun noTomato(): Nothing = throw NoTomatoException();
}