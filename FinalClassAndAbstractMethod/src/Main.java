abstract class Bangladesh {
    abstract void capital();
    void currency() {
        System.out.println("Taka is the currency here");
    }
}

class Info extends Bangladesh {
    @Override
    void capital() {
        System.out.println("Dhaka is the capital");
    }
}

final class Info2 extends Bangladesh {
    @Override
    void capital() {
        System.out.println("Dhaka is the capital");
    }
}

public class Main {
    public static void main(String[] args) {

        Bangladesh bd = new Info();
        bd.capital();
        bd.currency();


        Bangladesh bd2 = new Info2();
        bd2.capital();
        bd2.currency();
    }
}
