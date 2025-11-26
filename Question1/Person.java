public class Person {

    protected String name;
    protected String phoneNumber;

    public Person(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void showInfo() {
        System.out.println("Name: " + name + ", Phone: " + phoneNumber);
    }

    public String getInfo() {
        return "Name: " + name + ", Phone: " + phoneNumber;
    }
}
