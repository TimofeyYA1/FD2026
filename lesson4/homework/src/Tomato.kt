package homework

class Tomato(val variety: String? = null) {
    fun label(): String {
        val nam = variety?.trim() ?: return "Без сорта";
        return nam
    }
}
