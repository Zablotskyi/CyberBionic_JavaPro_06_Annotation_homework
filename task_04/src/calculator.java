/**
 * Клас з методом, над яким стоїть анотація @Math.
 */
class Calculator {

    @Math(num1 = 100, num2 = 200)
    public void mathSum(int num1, int num2) {
        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
    }
}