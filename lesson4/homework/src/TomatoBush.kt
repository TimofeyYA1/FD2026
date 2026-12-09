package homework

//**Откуда берётся сорт?** Его задают при создании куста. Например, `TomatoBush("Черри")` выращивает помидоры сорта «Черри». `TomatoBush()` создаёт куст без сорта: у его плодов `variety` будет `null`, а `label()` покажет «Без сорта».
//
//**Как куст хранит плоды?** У каждого куста свой счётчик успешных поливов и свой список зрелых помидоров. Когда созревает плод, куст создаёт отдельный `Tomato` со своим сортом и кладёт его в список. После сбора помидора в списке больше нет,
// но его сорт остаётся прежним. Лейка только даёт воду: одной лейкой можно поливать разные кусты.
//
//- `water(can)` расходует воду из переданной лейки. Каждые три **успешных** полива добавляют новый `Tomato` с сортом этого куста. Если лейка пуста, рост не меняется. Несорванные плоды не мешают новым созревать.
//- `peek()` показывает первый зрелый плод, не снимая его. Если плодов нет, возвращает `null`.
//- `harvest()` снимает и возвращает тот же плод. Если плодов нет, вызови свою `noTomato(): Nothing`, которая бросает готовое `NoTomatoException`. Сбор не сбрасывает рост следующего плода.
//
//Если не знаешь, с чего начать со списком: `mutableListOf<Tomato>()` создаёт пустой список; `add` добавляет в конец; `firstOrNull` смотрит первый элемент; `removeFirstOrNull` удаляет и возвращает первый элемент.
//
//Самопроверка: после двух поливов плода нет; неудачная третья попытка ничего не меняет; после долива третий успешный полив даёт плод. После шести успешных поливов можно снять два разных плода.

class NoTomatoException : IllegalStateException("Зрелых плодов нет")

class TomatoBush(private val variety: String? = null) {
    var watery : Int = 0
    val tomatoes : MutableList<Tomato> = mutableListOf<Tomato>()
    fun water(can: WateringCan) {
        can.pour()
        watery++

        if(watery == 3) {
            tomatoes.add(Tomato(variety))
            watery = 0
        }
    }
    fun peek() : Tomato?{
        if(tomatoes.isNotEmpty())
            return tomatoes[0]
        else
            return null
    }
    fun harvest(): Tomato {
        val t = tomatoes.firstOrNull()
        if(t != null) {
            tomatoes.remove(t)
            return t;
        }
        else {
            noTomato()
        }
    }
    private fun noTomato(): Nothing {
        throw NoTomatoException()
    }
}