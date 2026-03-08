public class Main {
    public static void main(String[] args) {
        String s = "Comfortably Numb";
        System.out.println("Length: " + s.length());
        System.out.println("In Uppercase: " + s.toUpperCase());
        System.out.println("In Lowercase: " + s.toLowerCase());
        System.out.println("Char at index 9: " + s.charAt(9));
        System.out.println("Substring (0, 5): " + s.substring(0, 5));
        System.out.println("Contains 'Hope': " + s.contains("Hope"));
        System.out.println("Replace 'Numb' with 'Energytic': " + s.replace("Numb", "Energytic"));
        System.out.println("Starts with 'Numb': " + s.startsWith("Numb"));
        System.out.println("Ends with 'Numb': " + s.endsWith("Numb"));
    }
}
