
import java.time.LocalDate;

public class Employee {

    private String code;
    private String name;
    private String manager;
    private String designation;
    private LocalDate joiningDate;
    private double annualSalary;

    public Employee(String code,
                    String name,
                    String manager,
                    String designation,
                    LocalDate joiningDate,
                    double annualSalary) {

        this.code = code;
        this.name = name;
        this.manager = manager;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.annualSalary = annualSalary;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {

        return "\nEmployee Code: " + code +
                "\nName: " + name +
                "\nManager: " + manager +
                "\nDesignation: " + designation +
                "\nJoining Date: " + joiningDate +
                "\nAnnual Salary: " + annualSalary;
    }
}