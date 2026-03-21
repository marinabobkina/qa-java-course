package lesson2;

/*
2. Написать метод, которому в качестве параметра передается целое число, метод должен напечатать в консоль, положительное
ли число передали или отрицательное. Замечание: ноль считаем положительным числом.
 */

public class PrintSign {
    public static void main(String[] args) {
        printSign(5);   // Положительное
        printSign(-3);  // Отрицательное
        printSign(0);   // Положительное (ноль по условию считаем положительным)
    }

    public static void printSign(int number) {
        if (number >= 0) {
            System.out.println("Положительное");
        } else {
            System.out.println("Отрицательное");
        }
    }
}
