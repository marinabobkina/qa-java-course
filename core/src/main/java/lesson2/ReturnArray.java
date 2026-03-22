package lesson2;
import java.util.Arrays;

/*
9. * Написать метод, принимающий на вход два аргумента: len и initialValue, и возвращающий одномерный массив типа int
длиной len, каждая ячейка которого равна initialValue;
 */

public class ReturnArray {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(returnArray(5, 8)));
    }
    public static int[] returnArray(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue);
        return arr;

    }
}
