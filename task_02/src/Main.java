import java.lang.reflect.Method;

//Завдання 2
//Написати калькулятор з використанням анотацій, анотація передає 2 параметри.
//Зробити повну документацію всіх полів, методів, конструкторів класу використовуючи інструкцію Documented, або
//документаційні коментарі.
public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        runOperation(calculator, "add", "+");
        runOperation(calculator, "sub", "-");
        runOperation(calculator, "mul", "*");
        runOperation(calculator, "div", "/");
    }

    private static void runOperation(Calculator calculator, String methodName, String sign) {
        try {
            Method method = Calculator.class.getDeclaredMethod(methodName);
            Calc calc = method.getAnnotation(Calc.class);

            if (calc == null) {
                System.out.println("Метод " + methodName + "не має анотації @Calc");
                return;
            }

            double a = calc.a();
            double b = calc.b();

            double result;
            switch (methodName) {
                case "add":
                    result = a + b;
                    break;
                case "sub":
                    result = a - b;
                    break;
                case "mul":
                    result = a * b;
                    break;
                case "div":
                    if (b == 0) throw new ArithmeticException("Ділення на нуль неможливе!");
                    result = a / b;
                    break;
                default:
                    throw new IllegalArgumentException("Невідомий метод: " + methodName);
            }

            System.out.println(a + " " + sign + " " + b + " = " + result);

        } catch (Exception e) {
            System.out.println("Помилка виконання " + methodName + ": " + e.getMessage());
        }
    }
}
