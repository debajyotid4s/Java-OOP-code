
class SEC {
    void teaches() {
        System.out.println("SEC is teaching engineering");
    }
}
class CSE extends SEC {
    void TopDept() {
        System.out.println("CSE is the brightest Dept of SEC");
    }
}
public class Main {
    public static void main(String[] args) {
            CSE cse = new CSE();
            cse.teaches();
            cse.TopDept();
    }
}