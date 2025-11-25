import java.util.Scanner;

public class HWArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Спрашиваем, сколько чисел пользователь хочет ввести
        System.out.print("Сколько чисел хотите ввести? ");
        int n = sc.nextInt();

        // Создаём массив указанного размера
        int[] numbers = new int[n];

        // Заполняем массив числами, которые вводит пользователь
        System.out.println("Введите " + n + " чисел:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        // Выводим все введённые числа на экран
        System.out.println("\nВы ввели:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        // Очищаем буфер Scanner после ввода чисел
        sc.nextLine();

        // Создаём массив для 3 любимых предметов
        String[] favorites = new String[3];

        // Пользователь вводит 3 любимых предмета (строки)
        System.out.println("\n\nВведите 3 ваших любимых предмета/вещи:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Предмет " + (i + 1) + ": ");
            favorites[i] = sc.nextLine();
        }

        // Выводим список любимых предметов
        System.out.println("\nВаши любимые предметы:");
        for (String item : favorites) {
            System.out.println("- " + item);
        }
    }
}

