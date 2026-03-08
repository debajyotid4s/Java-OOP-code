interface Dhaka {
    void capital();
}

interface Barishal {
    void southernCity();
}

class Bangladesh implements Dhaka, Barishal {
    public void capital() {
        System.out.println("Dhaka is the Capital of Bangladesh");
    }
    public void southernCity() {
        System.out.println("Barishal is a southern city of Bangladesh");
    }
}

public class Main {
    public static void main(String[] args) {
       Bangladesh bd = new Bangladesh();
        bd.capital();
        bd.southernCity();
    }
}
