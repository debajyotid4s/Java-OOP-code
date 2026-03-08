class Bangladesh {
    void bangladesh() {
        System.out.println("Bangladesh is a small country");
    }
}
class Capital extends Bangladesh {
    void capital() {
        System.out.println("Dhaka is the capital of Bangladesh");
    }
}
class Speciality extends Capital {
    void speciality() {
        System.out.println("Dhaka is famous for it's Traffic jam and pollution");
    }
}

public class Main {
    public static void main(String[] args) {
        Speciality dhaka = new Speciality();
        dhaka.bangladesh();
        dhaka.capital();
        dhaka.speciality();
    }
}
