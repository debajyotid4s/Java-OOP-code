//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class A{
    String name;
    int age;

    public A(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}
public class Main {
    public static void main(String[] args) {
        A obj = new A("Debajyoti", 21);
        obj.displayInfo();
    }
}