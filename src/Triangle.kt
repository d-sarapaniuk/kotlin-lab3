class Triangle(
    x1: Double, y1: Double,
    x2: Double, y2: Double,
    x3: Double, y3: Double
) : Figure() {

    private var _coords = listOf(
        x1 to y1,
        x2 to y2,
        x3 to y3
    )

    var coords: List<Pair<Double, Double>>
        get() = _coords
        set(value) {
            if (value.size != 3)
                throw IllegalArgumentException("Triangle must have exactly three vertices")

            if (!isValidTriangle(value))
                throw IllegalArgumentException("Triangle with these vertices cannot exist")

            _coords = value
        }

    private fun sideLength(a: Pair<Double, Double>, b: Pair<Double, Double>): Double {
        val dx = b.first - a.first
        val dy = b.second - a.second
        return kotlin.math.sqrt(dx * dx + dy * dy)
    }

    private fun isValidTriangle(points: List<Pair<Double, Double>>): Boolean {
        val (a, b, c) = points

        val ab = sideLength(a, b)
        val bc = sideLength(b, c)
        val ca = sideLength(c, a)

        return ab + bc > ca && ab + ca > bc && bc + ca > ab
    }

    init {
        if (!isValidTriangle(_coords))
            throw IllegalArgumentException("Triangle with these vertices cannot exist")
    }

    override fun perimeter(): Double {
        val (a, b, c) = _coords
        return sideLength(a, b) +
                sideLength(b, c) +
                sideLength(c, a)
    }

    override fun area(): Double {
        val (a, b, c) = _coords
        val ab = sideLength(a, b)
        val bc = sideLength(b, c)
        val ca = sideLength(c, a)

        val s = (ab + bc + ca) / 2
        return kotlin.math.sqrt(s * (s - ab) * (s - bc) * (s - ca))
    }
}
