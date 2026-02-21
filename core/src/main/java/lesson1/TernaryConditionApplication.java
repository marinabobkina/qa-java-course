package lesson1;

public class TernaryConditionApplication {
    public static void main(String[] args) {
        checkSumSign();
    }

    public static void checkSumSign() {
        int a = 2;
        int b = 3;
        System.out.println(a + b >= 0 ? "Сумма положительная" : "Сумма отрицательная");
    }
}
