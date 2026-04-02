import java.lang.reflect.Method;

//Завдання 4
//Створити свою інструкцію, яка міститиме параметри для методу, виконати додавання 2-х чисел.
//@Math(num1 = 100, num2 = 200)
//public void mathSum(int num1, int num2)
public class Main {
    public static void main(String[] args) throws Exception {
        Calculator calculator = new Calculator();

        Method method = Calculator.class.getDeclaredMethod("mathSum", int.class, int.class);

        Math math = method.getAnnotation(Math.class);

        if (math == null) {
            System.out.println("Анотацію @Math не знайдено");
        }

        int a = math.num1();
        int b = math.num2();

        method.invoke(calculator, a, b);
    }
}
