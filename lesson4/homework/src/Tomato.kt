package homework

}
class Tomato(val variety: String? = null) {

    fun label(): String =
        variety?.replaceFirstChar { it.uppercaseChar() } ?: "Без сорта"
}