package hello;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    private final CalculatorService calculator = new CalculatorService();

    @Test
    public void testAddition() {
        double result = calculator.calculate("2+2");
        assertEquals(4.0, result, "2+2 має дорівнювати 4");
    }

//    @Test
    public void testFailing() {
        double result = calculator.calculate("5-1");
        assertEquals(2.0, result, "Цей тест має впасти");
    }
}