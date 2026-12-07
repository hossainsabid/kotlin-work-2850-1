// COMP2850 Portfolio: Week 1
// Program to compute area of a triangle

import kotlin.math.sqrt
import kotlin.system.exitProcess

fun main(lengths: Array <String>){
    try {
        if (lengths.size != 3) {
            throw IllegalArgumentException("Error: values for a, b, c required on command line")
        }
    } catch(error: IllegalArgumentException) {
        println(error.message)
        exitProcess(1)
    }
    
    val numbers = mutableListOf<Float>()
    
    for (item in lengths) {
        numbers.add(item.toFloat())
    }
    
    val (a,b,c) = numbers
    val s = (a + b + c) / 2
    
    val areaSquared = s * (s - a) * (s - b) * (s - c)
    val area = sqrt(areaSquared)
    
    println("Area = %.5f".format(area))
}