public class Main {
//Избегание избыточного использования исключений
    public static void main(String[] args) {
        System.out.println(divide(10, 2)); // 5
        System.out.println(divide(10, 0)); // 0
    }

    public static int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }
        return a / b;
    }
}
