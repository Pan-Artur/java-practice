import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) throws Exception {
        int num1;
        int num2;
        String operator;
        int result;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть перше число: ");
        num1 = scanner.nextInt();

        System.out.print("Введіть друге число: ");
        num2 = scanner.nextInt();

        System.out.print("Введіть оператор: ");
        operator = scanner.next();

        scanner.close();

        if (operator.equals("+")) {
            result = add(num1, num2);
        } else if (operator.equals("-")) {
            result = subtract(num1, num2);
        } else if (operator.equals("*")) {
            result = multiply(num1, num2);
        } else if (operator.equals("/")) {
            result = divide(num1, num2);
        } else {
            throw new Exception("Invalid operator");
        }

        System.out.printf("Результат: %d %s %d = %d\n", num1, operator, num2, result);
    }

    private static int add(int num1, int num2) {
        return num1 + num2;
    }

    private static int subtract(int num1, int num2) {
        return num1 - num2;
    }

    private static int multiply(int num1, int num2) {
        return num1 * num2;
    }

    private static int divide(int num1, int num2) {
        return num1 / num2;
    }
}
