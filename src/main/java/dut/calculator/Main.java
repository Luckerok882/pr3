package dut.calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Calculator calculator = new Calculator();

        System.out.println("Калькулятор. Операції: + - * / sqrt. Для виходу введіть exit.");

        while (true) {
            System.out.print("Введіть перше число: ");
            String first = br.readLine();
            if (first == null || first.trim().equals("exit")) {
                break;
            }

            System.out.print("Введіть операцію: ");
            String operation = br.readLine().trim();

            String second = "0";
            if (!operation.equals("sqrt")) {
                System.out.print("Введіть друге число: ");
                second = br.readLine();
            }

            try {
                double a = parseNumber(first);
                double b = parseNumber(second);
                double result = calculator.calculate(a, operation, b);
                System.out.println("Результат: " + result);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести число");
            } catch (ArithmeticException e) {
                System.out.println("Помилка: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.out.println("Помилка: " + e.getMessage());
            } finally {
                System.out.println("Обробку запиту завершено.");
                System.out.println();
            }
        }
    }

    public static double parseNumber(String input) {
        // щоб працювало і з комою, і з крапкою
        return Double.parseDouble(input.trim().replace(',', '.'));
    }
}
