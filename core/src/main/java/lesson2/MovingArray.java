package lesson2;

/*
** Написать метод, которому на вход подается одномерный массив и число n (может быть положительным, или отрицательным),
при этом метод должен сместить все элементы массива на n позиций. Элементы смещаются циклично. Для усложнения задачи
нельзя пользоваться вспомогательными массивами. Примеры: [ 1, 2, 3 ] при n = 1 (на один вправо) -> [ 3, 1, 2 ];
[ 3, 5, 6, 1] при n = -2 (на два влево) -> [ 6, 1, 3, 5 ]. При каком n в какую сторону сдвиг можете выбирать сами.
 */

import java.util.Arrays;

public class MovingArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        movingArray(a, 1);
        System.out.println(Arrays.toString(a));

        int[] b = {3, 5, 6, 1};
        movingArray(b, -2);
        System.out.println(Arrays.toString(b));
    }
    public static void movingArray(int[] arr, int n) {
        if (arr == null || arr.length == 0) {
            return;
        }
        int len = arr.length;
        int k = n % len;
        if (k < 0) {
            k += len;
        }
        // k — число шагов вправо в диапазоне [0, len - 1]
        reverse(arr, 0, len - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, len - 1);
    }
    private static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int tmp = arr[left];
            arr[left] = arr[right];
            arr[right] = tmp;
            left++;
            right--;
        }
    }
}
