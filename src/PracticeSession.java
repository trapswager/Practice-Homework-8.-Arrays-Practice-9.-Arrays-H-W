public class PracticeSession {
    public static void main(String[] args) {

        // 1. Создаем массив из 10 чисел
        int[] numbers = {3, 8, 11, 4, 9, 12, 5, 7, 2, 10};

        // 2. Считаем сумму нечетных чисел
        int sumOdd = 0;
        for (int n : numbers) {
            if (n % 2 != 0) {
                sumOdd += n;
            }
        }

        // 3. Вывод всех элементов и суммы нечетных
        System.out.println("Elements of array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }
        System.out.println("Sum of odd numbers = " + sumOdd);

        // 4. Поиск элемента
        int searchValue = 9;
        int index = -1;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchValue) {
                index = i;
                break;
            }
        }
        if (index != -1)
            System.out.println("Value " + searchValue + " found at index " + index);
        else
            System.out.println("Value " + searchValue + " not found");

        // 5. Копия массива
        int[] copy = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            copy[i] = numbers[i];
        }

        System.out.println("Copy array created successfully!");
    }
}
