//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Jamal", 22);
        Car car1 = new Car("BanglaGari", "ABx");

        System.out.println("Person Details:");
        person1.displayPersonInfo();

        System.out.println("Car Details:");
        car1.displayCarInfo();
    }
}
