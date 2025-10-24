import java.time.*;

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name; this.salary = salary; this.hireDate = hireDate;
    }

    public int getYearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }
}

public class EmployeeYearsServiceExample {
    public static void main(String[] args) {
        Employee e = new Employee("Sam", 60000, LocalDate.of(2015, 3, 1));
        System.out.println("Years of service: " + e.getYearsOfService());
    }
}