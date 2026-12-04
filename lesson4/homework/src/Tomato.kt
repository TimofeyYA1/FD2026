package homework

class Tomato(val variety: String? = null) {
    fun label(): String {
        val varietyt = variety?.trim() ?: return "Без сорта"
        return varietyt
    }
}
