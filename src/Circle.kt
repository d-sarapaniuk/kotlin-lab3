class Circle(radius: Double) : Figure() {

    private var _radius = radius

    init {
        if (_radius <= 0) throw IllegalArgumentException("Radius must be positive")
    }

    var radius: Double
        get() = _radius
        set(value) {
            if (value <= 0) throw IllegalArgumentException("Radius must be positive")
            _radius = value
        }

    override fun area(): Double = Math.PI * radius * radius
    override fun perimeter(): Double = 2 * Math.PI * radius
}
