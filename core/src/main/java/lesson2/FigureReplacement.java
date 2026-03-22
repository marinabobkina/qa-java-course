package lesson2;

/*
5. Задать целочисленный массив, состоящий из элементов 0 и 1. Например: [ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ]. С помощью цикла
и условия заменить 0 на 1, 1 на 0;
 */

public class FigureReplacement {
    public static void main(String[] args) {
        figureReplacement(new int[] {1, 1, 0, 0, 1, 0, 1, 1, 0, 0});
    }

    public static void figureReplacement(int[] bits) {
        System.out.print("Результат: [");
        for (int i = 0; i < bits.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            int inversed = bits[i] == 1 ? 0: 1;
            System.out.print(inversed);
        }
        System.out.print("]");
    }
}
