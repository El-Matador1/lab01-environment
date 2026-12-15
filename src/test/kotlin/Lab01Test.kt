import kotlin.test.Test
import kotlin.test.assertEquals

class Lab01Test {
    @Test
    fun `greeting returns expected welcome message`() {
        assertEquals("Hello, Kotlin Backend Development!", greeting())
    }
}
