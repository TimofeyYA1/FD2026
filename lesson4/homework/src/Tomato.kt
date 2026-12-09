package homework

class Tomato(val variety: String? = null) {
    fun label(): String {
        // Если сорт есть — убираем пробелы по краям (trim).
        // Если сорта нет (null) — ?. вернёт null, и тогда ?: подставит "Без сорта".
        return variety?.trim() ?: "Без сорта"
    }
}
