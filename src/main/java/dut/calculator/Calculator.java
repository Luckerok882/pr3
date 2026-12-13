package dut.calculator;

public class Calculator {

    public double add(double a, double b) throws InvalidInputException {
        checkNumbers(a, b);
        return a + b;
    }

    public double subtract(double a, double b) throws InvalidInputException {
        checkNumbers(a, b);
        return a - b;
    }

    public double multiply(double a, double b) throws InvalidInputException {
        checkNumbers(a, b);
        return a * b;
    }

    public double divide(double a, double b) throws InvalidInputException {
        checkNumbers(a, b);
        // для double ділення на 0 не кидає виключення, а дає Infinity, тому перевіряємо самі
        if (b == 0) {
            throw new ArithmeticException("Ділення на нуль неможливе");
        }
        return a / b;
    }

    public double sqrt(double a) throws InvalidInputException {
        checkNumbers(a, 0);
        if (a < 0) {
            throw new InvalidInputException("Не можна знайти квадратний корінь з від'ємного числа: " + a);
        }
        return Math.sqrt(a);
    }

    public double calculate(double a, String operation, double b) throws InvalidInputException {
        switch (operation) {
            case "+":
                return add(a, b);
            case "-":
                return subtract(a, b);
            case "*":
                return multiply(a, b);
            case "/":
                return divide(a, b);
            case "sqrt":
                return sqrt(a);
            default:
                throw new InvalidInputException("Невідома операція: " + operation);
        }
    }

    // NaN і нескінченність теж вважаємо некоректними даними
    private void checkNumbers(double a, double b) throws InvalidInputException {
        if (Double.isNaN(a) || Double.isNaN(b) || Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new InvalidInputException("Некоректне число");
        }
    }
}
