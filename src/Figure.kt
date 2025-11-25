open class Figure {
    open fun area(): Double {
        throw NotImplementedError("Area is not implemented")
    }

    open fun perimeter(): Double {
        throw NotImplementedError("Perimeter is not implemented")
    }

    fun printInfo() {
        println("Area: ${area()}")
        println("Perimeter: ${perimeter()}")
    }
}