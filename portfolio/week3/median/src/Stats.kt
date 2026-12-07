// Portfolio 1.3

fun median(values: List<Float>): Float {
    val sorted = values.sorted()
    val isEven = (sorted.size) % 2 == 0
    
    if (sorted.size == 0) {
        throw IllegalArgumentException()
    }
    
    if (isEven) {
        val index1 = (sorted.size) / 2
        val index2 = index1 + 1
        
        val output = ((sorted[index1 - 1] + sorted[index2 - 1]) / 2).toFloat()
        return output
        
    } else {
        val index = ((sorted.size) / 2) + 1
        val output = (sorted[index - 1]).toFloat()
        return output
    }
}

fun display(data: List<Float>): Unit {
    println("Median = ${median(data)}")
    println("Mean = ${data.average()}")
    println("Minimum = ${data.min()}")
    println("Maximum = ${data.max()}")
}
