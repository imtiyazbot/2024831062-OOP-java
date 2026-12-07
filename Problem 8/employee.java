
abstract class Employee {

    String name;
    int id;
    String department;

    Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    abstract double calculatePay();
}

class FullTimeEmployee extends Employee {

    double fixedSalary;

    FullTimeEmployee(String name, int id, String department, double fixedSalary) {
        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {

    double hourlyRate;
    int hoursWorked;

    PartTimeEmployee(String name, int id, String department, double hourlyRate, int hoursWorked) {
        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {

    String projectName;
    double contractAmount;

    ContractEmployee(String name, int id, String department, String projectName, double contractAmount) {
        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    double calculatePay() {
        return contractAmount;
    }
}

public class employee {

    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee("Emon", 101, "IT", 50000);

        Employee e2 = new PartTimeEmployee("Rahim", 102, "HR", 500, 40);

        Employee e3 = new ContractEmployee("Karim", 103, "Software", "Website Project", 30000);

        System.out.println("Full Time Employee Pay: " + e1.calculatePay());

        System.out.println("Part Time Employee Pay: " + e2.calculatePay());

        System.out.println("Contract Employee Pay: " + e3.calculatePay());
    }
}
