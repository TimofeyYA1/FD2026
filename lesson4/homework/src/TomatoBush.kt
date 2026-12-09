package homework

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    // Сколько успешных поливов было с момента появления последнего помидора
    private var wateringCount = 0

    // Зрелые помидоры, которые ещё не сорвали
    private val tomatoes = mutableListOf<Tomato>()

    fun water(can: WateringCan) {
        // Если лейка пуста, pour() бросит исключение,
        // и код ниже не выполнится — рост куста не изменится.
        can.pour()
        wateringCount = wateringCount + 1

        // Каждые три успешных полива созревает новый помидор
        if (wateringCount == 3) {
            tomatoes.add(Tomato(variety))
            wateringCount = 0
        }
    }

    fun peek(): Tomato? {
        // Первый помидор в списке или null, если список пустой
        return tomatoes.firstOrNull()
    }

    fun harvest(): Tomato {
        // Снимаем первый помидор. Если его нет — бросаем NoTomatoException.
        return tomatoes.removeFirstOrNull() ?: noTomato()
    }

    private fun noTomato(): Nothing {
        throw NoTomatoException()
    }
}
