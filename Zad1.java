//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Zad1 {
    public static int[] findTwoSum(int[] arr, int X) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == X) {
                    return new int[]{i, j}; // возвращаем индексы
                }
            }
        }
        return new int[]{}; // если не найдено
    }

    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;

        int[] result = findTwoSum(numbers, target);
        if (result.length > 0) {
            System.out.println("Найденные индексы: " + result[0] + ", " + result[1]);
        } else {
            System.out.println("Подходящих элементов нет.");
        }
    }
}