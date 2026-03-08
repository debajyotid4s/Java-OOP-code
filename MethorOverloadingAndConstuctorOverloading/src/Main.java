public class Main {
    public static void main(String[] args) {
        StringAdder calc1 = new StringAdder();
        StringAdder calc2 = new StringAdder("Multiple");

        System.out.println("Addition of two Strings: " + calc1.add("SEC ", "CSE"));  // Calls add(int, int)
        System.out.println("Addition of three Strings: " + calc1.add("S ", "E ", "C "));  // Calls add(int, int, int)

    }
}