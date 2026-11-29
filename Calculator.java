import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double result = 0;
        boolean hasResult = false; // true, если уже есть результат предыдущей операции

        printHelp();

        while (true) {
            if (!hasResult) {
                System.out.print("Введите число: ");
                String input = scanner.next();

                if (isExitCommand(input)) {
                    break;
                }
                if (isClearCommand(input)) {
                    result = 0;
                    System.out.println("Результат сброшен: " + result);
                    continue;
                }

                try {
                    result = Double.parseDouble(input);
                    hasResult = true;
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: \"" + input + "\" не является числом. Попробуйте снова.");
                    continue;
                }
            }

            System.out.print("Введите операцию (+, -, *, /) или команду (C — сброс, S — выход): ");
            String input = scanner.next();

            if (isExitCommand(input)) {
                break;
            }
            if (isClearCommand(input)) {
                result = 0;
                hasResult = false;
                System.out.println("Результат сброшен: " + result);
                continue;
            }

            char operation = input.charAt(0);
            if (input.length() != 1 || "+-*/".indexOf(operation) == -1) {
                System.out.println("Ошибка: неподдерживаемая операция \"" + input + "\".");
                continue;
            }

            System.out.print("Введите второе число: ");
            String operandInput = scanner.next();

            if (isExitCommand(operandInput)) {
                break;
            }
            if (isClearCommand(operandInput)) {
                result = 0;
                hasResult = false;
                System.out.println("Результат сброшен: " + result);
                continue;
            }

            double operand;
            try {
                operand = Double.parseDouble(operandInput);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: \"" + operandInput + "\" не является числом. Попробуйте снова.");
                continue;
            }

            if (operation == '/' && operand == 0) {
                System.out.println("Ошибка: деление на ноль. Текущий результат не изменён: " + result);
                continue;
            }

            result = calculate(result, operation, operand);
            System.out.println("Результат: " + result);
        }

        System.out.println("Калькулятор выключен. Итоговый результат: " + result);
        scanner.close();
    }

    private static double calculate(double firstOperand, char operation, double secondOperand) {
        switch (operation) {
            case '+':
                return firstOperand + secondOperand;
            case '-':
                return firstOperand - secondOperand;
            case '*':
                return firstOperand * secondOperand;
            case '/':
                return firstOperand / secondOperand;
            default:
                throw new IllegalArgumentException("Неподдерживаемая операция: " + operation);
        }
    }

    private static boolean isClearCommand(String input) {
        return input.equalsIgnoreCase("c");
    }

    private static boolean isExitCommand(String input) {
        return input.equalsIgnoreCase("s");
    }

    private static void printHelp() {
        System.out.println("=== Консольный калькулятор ===");
        System.out.println("Операции: +, -, *, /");
        System.out.println("Команды: C — сброс результата, S — выход (регистр не важен)");
        System.out.println("Результат операции становится первым операндом следующей.");
        System.out.println();
    }
}
