//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class A{
    public int mul(int x, int y){
        return x * y;
    }
}
class B extends A{
    public int mul(int x, int y){
        return x * y * (-1);
    }
}

public class Main {
    public static void main(String[] args) {
        B obj = new B();
        int mul = obj.mul(3, 5);
        System.out.println(mul);
    }
}