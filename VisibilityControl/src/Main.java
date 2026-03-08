class Info {
    private String name;
    int age;
    protected String address;
    public String institute;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

public class Main {
    public static void main(String[] args) {
        Info d = new Info();
        d.setName("Debajyoti Das");
        System.out.println(d.getName());
        d.age = 22;
        System.out.println(d.age);
        d.institute = "Sylhet Engineering College";
        System.out.println(d.institute);

        d.address = "Pirojpur";
        System.out.println(d.address);

    }
}
