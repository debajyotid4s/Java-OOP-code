import java.util.Scanner;

public class MultipleCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userInput = sc.nextLine();
        try {
            int number = Integer.parseInt(userInput);
            int result = 100 / number;

            System.out.println(result);
        } catch (NumberFormatException e) {
            System.out.println("Please enter int type which is greater than 0.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println("Scanner closed.");
        }
    }
}
