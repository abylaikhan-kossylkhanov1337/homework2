import java.util.Arrays;
//Избегание ненужного использования LINQ
public class Main {

    public static void main(String[] args) {
        int[] numbers = {5, -3, 2, 0, 9, -1};
        printPositiveNumbers(numbers);
    }

    public static void printPositiveNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return;
        }


        Arrays.sort(numbers);


        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}
