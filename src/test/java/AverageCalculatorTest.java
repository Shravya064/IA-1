
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AverageCalculatorTest {

    @Test
    public void testAverageOfThree() {
        double result = AverageCalculator.averageOfThree(2, 3, 4);
        assertEquals(3.0, result, 0.001);
    }

    @Test
    public void testAverageOfTwo() {
        double result = AverageCalculator.averageOfTwo(2, 3);
        assertEquals(2.5, result, 0.001);
    }
}
