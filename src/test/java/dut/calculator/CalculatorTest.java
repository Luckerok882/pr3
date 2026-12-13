package dut.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    public void testBasicOperations() throws InvalidInputException {
        Assertions.assertEquals(5.0, calculator.add(2, 3));
        Assertions.assertEquals(-1.0, calculator.subtract(2, 3));
        Assertions.assertEquals(6.0, calculator.multiply(2, 3));
        Assertions.assertEquals(2.5, calculator.divide(5, 2));
        Assertions.assertEquals(3.0, calculator.sqrt(9));
    }

    @Test
    public void testDivideByZero() {
        Assertions.assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    public void testStringInsteadOfNumber() {
        Assertions.assertThrows(NumberFormatException.class, () -> Main.parseNumber("abc"));
        Assertions.assertThrows(NumberFormatException.class, () -> Main.parseNumber(""));
    }

    @Test
    public void testSqrtOfNegativeNumber() {
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.sqrt(-4));
    }

    @Test
    public void testUnknownOperation() {
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.calculate(2, "%", 3));
    }

    @Test
    public void testNaNInput() {
        Assertions.assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1));
    }
}
