public class laba1 {
    public static void main(String[] args)
    {
        int[] numbers = {5, 10, 15, 20, 25, 30};
        int sum = 0;
        int size = numbers.length;
        // Выводим массив
        System.out.print("Массив: ");
        for (int i = 0; i < size; i++)
        {
            sum += numbers[i];
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
        double average = (double) sum / size;
        // Выводим результаты
        System.out.println("Сумма элементов массива: " + sum);
        System.out.println("Среднее арифметическое: " + average);
    }
}
