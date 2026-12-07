// COMP2850 Portfolio: Week 4
// Triangle Class

import kotlin.math.sqrt

class Triangle(val sideA: Double, val sideB: Double, val sideC: Double) {
    
    init {
        if (!(sideA < (sideB + sideC) && sideB < (sideA + sideC) && sideC < (sideA + sideB))){
            throw IllegalArgumentException()
        } 
    }
    
    val perimeter: Double 
        get() = sideA + sideB + sideC
    val semiPerimeter: Double 
        get()= perimeter / 2
    val area 
        get() = sqrt(semiPerimeter * (semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC))

    override fun toString(): String {
        return "Triangle($sideA, $sideB, $sideC)"
    }
    
}
