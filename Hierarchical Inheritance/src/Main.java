
class SEC {
    void depts() {
        System.out.println("CSE, EEE, CE");
    }
}

class CSE extends SEC {
    void batch1() {
        System.out.println("16th batch running of CSE");
    }
}
class EEE extends SEC{
    void batch2() {
        System.out.println("8th batch running of EEE");
    }
}


public class Main {
    public static void main(String[] args) {
        EEE eee = new EEE();
        eee.depts();
        eee.batch2();

        CSE cse = new CSE();
        cse.depts();
        cse.batch1();
    }
}