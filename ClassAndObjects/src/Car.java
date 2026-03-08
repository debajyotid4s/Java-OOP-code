public class Car {
    String brand;
    String model;

    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void displayCarInfo() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
    }
}
