
public class Main_original {
    public static void main(String[] args) {

        // --- Customers ---
        Customer c1 = new Customer("Ali", "09120000001");
        Customer c2 = new Customer("Sara", "09120000002");
        Customer c3 = new Customer("Reza", "09120000003");
        Customer c4 = new Customer("Nima", "09120000004");
        Customer c5 = new Customer("Maryam", "09120000005");

        Customer[] customers = { c1, c2, c3, c4, c5 };

        // --- Employees ---
        Employee e1 = new Employee("Hassan", "093500001", "Chef", 12000000);
        Employee e2 = new Employee("Farhad", "093500002", "Accountant", 10000000);
        Employee e3 = new Employee("Omid", "093500003", "Waiter", 7500000);

        e1.addHoursWorked(170);
        e2.addHoursWorked(165);
        e3.addHoursWorked(180);

        Employee[] employees = { e1, e2, e3 };

        // --- Menu ---
        MenuItem m1 = new Food(1, "Pizza", 400000, "food", "Medium", 25);
        MenuItem m2 = new Food(2, "Burger", 300000, "food", "Mild", 20);
        MenuItem m3 = new Food(3, "Pasta", 350000, "food", "Spicy", 22);

        MenuItem m4 = new Beverage(4, "Tea", 60000, "beverage", "Large", "Hot");
        MenuItem m5 = new Beverage(5, "Soda", 50000, "beverage", "Medium", "Cold");
        MenuItem m6 = new Beverage(6, "Coffee", 90000, "beverage", "Small", "Hot");

        MenuItem[] menu = { m1, m2, m3, m4, m5, m6 };

        // --- Orders ---
        Order[] orders = new Order[15]; // 5 customers × 3 orders each
        int index = 0;

        for (int i = 0; i < customers.length; i++) {
            for (int j = 0; j < 3; j++) {
                Order o = new Order(customers[i]);

                o.addItem(m1); // Pizza
                o.addItem(m4); // Tea
                o.addItem(m6); // Coffee

                o.calculateTotal();
                orders[index] = o;
                index++;
            }
        }

        // --- Find most loyal customer ---
        Customer bestCustomer = customers[0];

        for (int i = 0; i < customers.length; i++) {
            if (customers[i].getLoyaltyPoints() > bestCustomer.getLoyaltyPoints()) {
                bestCustomer = customers[i];
            }
        }

        // --- Print ---
        System.out.println("\n--- MENU ---");
        for (int i = 0; i < menu.length; i++) {
            System.out.println(menu[i].getDetails());
        }

        System.out.println("\n--- CUSTOMERS ---");
        for (int i = 0; i < customers.length; i++) {
            System.out.println(customers[i].getInfo());
        }

        System.out.println("\n--- EMPLOYEES ---");
        for (int i = 0; i < employees.length; i++) {
            System.out.println(employees[i].getInfo() + ", Salary: " + employees[i].calculateSalary());
        }

        System.out.println("\n--- ORDERS ---");
        for (int i = 0; i < orders.length; i++) {
            System.out.println(orders[i].getOrderSummary());
        }

        System.out.println("\n--- MOST LOYAL CUSTOMER ---");
        System.out.println(bestCustomer.getInfo());
    }
}

