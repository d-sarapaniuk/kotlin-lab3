import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class TriangleTest {

    @Test
    fun perimeterCalculation() {
        val t = Triangle(0.0,0.0, 3.0,0.0, 0.0,4.0)
        assertEquals(12.0, t.perimeter(), 0.0001)
    }

    @Test
    fun areaCalculation() {
        val t = Triangle(0.0,0.0, 3.0,0.0, 0.0,4.0)
        assertEquals(6.0, t.area(), 0.0001)
    }

    @Test
    fun triangleDoesNotExist() {
        assertThrows(IllegalArgumentException::class.java) {
            Triangle(0.0, 0.0, 1.0, 1.0, 2.0, 2.0)
        }
    }

}
