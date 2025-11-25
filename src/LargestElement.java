public class LargestElement {
    public static void main(String[] args) {
        int[] numbers = {3, 7, 2, 9, 5};

        int largest = numbers[0]; // считаем первый элемент самым большим

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Largest number is: " + largest);
    }
}
