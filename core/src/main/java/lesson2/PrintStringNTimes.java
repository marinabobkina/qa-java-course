package lesson2;

/*
4. Написать метод, которому в качестве аргументов передается строка и число, метод должен отпечатать в консоль указанную
строку, указанное количество раз;
*/

public class PrintStringNTimes {
    public static void main(String[] args) {
        printStringNTimes("У меня всё получится!", 5);
    }

    public static void printStringNTimes(String row, int n) {
        for (int i = 0; i < n; i++) {
            System.out.println(row);
        }
    }
}
