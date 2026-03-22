package lesson2;

/*
3. Написать метод, которому в качестве параметра передается целое число. Метод должен вернуть true, если число
отрицательное, и вернуть false если положительное. Замечание: ноль считаем положительным числом.
 */

public class TrueOrFalse {
    public static void main(String[] args) {
        System.out.println(trueOrFalse(-5));
    }

    public static boolean trueOrFalse(int number) {
        return number < 0;
        }
}
