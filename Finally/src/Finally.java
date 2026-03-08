public class Finally {
    public static void main(String[] args) {
        int result = 0;

        try {
            result = divide(1, 0);
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block");
        }
    }
    public static int divide(int a, int b) {
        return a / b;
    }
}
