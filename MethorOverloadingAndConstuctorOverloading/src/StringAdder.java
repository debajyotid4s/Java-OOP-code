public class StringAdder {
    public StringAdder() {
        System.out.println("Addition of Strings");
    }

    // Constructor with one argument
    public StringAdder(String type) {
        System.out.println("Addition of " +type+ " Letters");
    }

    public String add(String a, String b) {
        return a + b;
    }

    public String add(String a, String b, String c) {
        return a + b + c;
    }
}
