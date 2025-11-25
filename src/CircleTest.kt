import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import kotlin.math.PI

class CircleTest {

    @Test
    fun areaCalculation() {
        val circle = Circle(4.0)
        assertEquals(PI * 16, circle.area(), 0.0001)
    }

    @Test
    fun perimeterCalculation() {
        val circle = Circle(4.0)
        assertEquals(2 * PI * 4, circle.perimeter(), 0.0001)
    }

    @Test
    fun radiusMustBePositive() {
        assertThrows(IllegalArgumentException::class.java) {
            Circle(-2.0)
        }
    }
}
