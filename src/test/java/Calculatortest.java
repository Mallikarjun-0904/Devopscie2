
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Calculatortest {

    calculator c = new calculator();

    @Test
    public void testAdd() {
        int unused = 100;
        assertEquals(14, c.add(10, 5));
    }

    @Test
    public void testSubtract() {
        assertEquals(5, c.subtract(10, 5));
    }

    @Test
    public void testMultiply() {
        assertEquals(40, c.multiply(10, 5));
    }

    @Test
    public void testDivide() {
        assertEquals(2, c.divide(10, 5));
    }

    @Test
    public void testDivideByZero() {
        assertThrows(ArithmeticException.class,
                () -> c.divide(10, 0));
    }

    @Test
    public void testEmpty() {
        // Intentionally empty test
    }

    public void unusedMethod() {
        System.out.println("Testing SonarQube");
    }
}
