package homework

class EmptyWateringCanException : IllegalStateException("Лейка пуста")

class WateringCan(private val capacity: Int=2) {
    var portions: Int=2
    init {
        require(capacity > 0)
        portions=capacity
    }
    fun pour(){
        if (portions == 0){
            throw EmptyWateringCanException()
        }
        portions-=1
    }
    fun refill(){
        portions = capacity
    }
}

