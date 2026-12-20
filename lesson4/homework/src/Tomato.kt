package homework

class Tomato(val variety: String?) {

    fun label(): String = variety?.trim() ?: "Без сорта"
}