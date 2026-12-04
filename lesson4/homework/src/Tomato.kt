package homework

class Tomato(val variety: String? = null) {
    fun label(): String {
        val labeled = variety?.trim() ?: "Без сорта"
        return labeled
    }
}
