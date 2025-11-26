public class Employee extends Person {
    private static int Id_counter = 1;
    private String employeeId;
    private String position;
    private double salary;
    private int hoursWorked;

    public Employee(String name, String phoneNumber, String position, double salary) {
        super(name, phoneNumber);
        this.employeeId = String.format("E%03d", Id_counter++);
        this.position = position;
        this.salary = salary;
        this.hoursWorked = 0;
    }

    public String getEmployeeId() {
        return employeeId; }

    public String getPosition() {
        return position; }
    public void setPosition(String position) {
        this.position = position; }

    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary; }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public void addHoursWorked(int hours) {
        this.hoursWorked += hours;
    }

    public double calculateSalary() {
        if (hoursWorked <= 160) {
            return salary;
        } else {
            int overtime = hoursWorked - 160;
            return salary + (overtime * (salary / 160) * 1.5);
        }
    }

    @Override
    public String getInfo() {
        return String.format("ID: %s, Name: %s, Phone:%s, Position: %s, HoursWorked: %d",
                employeeId, name, phoneNumber, position, hoursWorked);
    }
}
