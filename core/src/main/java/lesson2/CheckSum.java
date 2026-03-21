package lesson2;

/*
1. Для каждого метода создавайте отдельный класс. Все классы поместите в один пакет (Например lesson_2).
После выполнения ДЗ сделайте commit (git commit) и загрузите его в удаленный репозиторий  GitHub (git push).
 */

/*
1. Написать метод, принимающий на вход два целых числа и проверяющий, что их сумма лежит в пределах от 10 до 20
(включительно), если да – вернуть true, в противном случае – false.
 */

public class CheckSum {
    public static void main(String[] args) {
        System.out.println(checkSum(5, 5));
    }

    public static String checkSum(int a, int b) {
        int result = a + b;

        if (result >= 10 && a + b <= 20) {
            return "true";
        } else {
            return "false";
        }
    }
}
