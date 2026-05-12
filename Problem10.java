import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Problem10 {

    static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. List all employees");
            System.out.println("2. Add employee");
            System.out.println("3. Search employee by code");
            System.out.println("4. Search employee by partial name");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    listEmployees();
                    break;

                case 2:
                    addEmployee(sc);
                    break;

                case 3:
                    searchByCode(sc);
                    break;

                case 4:
                    searchByName(sc);
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addEmployee(Scanner sc) {

    System.out.print("Enter employee code: ");
    String code = sc.nextLine();

    for (Employee emp : employees) {
        if (emp.getCode().equals(code)) {
            System.out.println("Employee with this code already exists!");
            return;
        }
    }

    System.out.print("Enter employee name: ");
    String name = sc.nextLine();

    System.out.print("Enter manager name: ");
    String manager = sc.nextLine();

    System.out.print("Enter designation: ");
    String designation = sc.nextLine();

    System.out.print("Enter joining date (dd-MM-yyyy): ");
    LocalDate joiningDate = null;

    while (joiningDate == null) {
        try {
            String dateInput = sc.nextLine();
            joiningDate = LocalDate.parse(dateInput, 
                      DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        }  catch (DateTimeParseException e) {
            System.out.print("Invalid format! Enter again (dd-MM-yyyy): ");
        }
    }

    System.out.print("Enter annual salary: ");
    double salary = sc.nextDouble();
    sc.nextLine();

    employees.add(new Employee(code, name, manager, designation, joiningDate, salary));
    System.out.println("Employee added successfully!");
}

    static void listEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        Collections.sort(employees,
                Comparator.comparing(Employee::getName));

        System.out.println("\n===== Employee List =====");

        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    static void searchByCode(Scanner sc) {

        System.out.print("Enter employee code to search: ");
        String code = sc.nextLine();

        boolean found = false;

        for (Employee emp : employees) {

            if (emp.getCode().equals(code)) {

                System.out.println("\nEmployee Found:");
                System.out.println(emp);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found.");
        }
    }

    static void searchByName(Scanner sc) {

        System.out.print("Enter partial employee name: ");
        String search = sc.nextLine().toLowerCase();

        boolean found = false;

        for (Employee emp : employees) {

            if (emp.getName()
                    .toLowerCase()
                    .contains(search)) {

                System.out.println(emp);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching employees found.");
        }
    }
}