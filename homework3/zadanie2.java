public class SalaryApp {
    //задание номер 2
    public static void main(String[] args) {

        Employee employee = new Employee("Alex", 1000);

        SalaryCalculator calculator = new PermanentSalaryCalculator();
        double salary = calculator.calculateSalary(employee);

        System.out.println("Salary: " + salary);
    }
}


class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}


interface SalaryCalculator {
    double calculateSalary(Employee employee);
}


class PermanentSalaryCalculator implements SalaryCalculator {

    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.2;
    }
}


class ContractSalaryCalculator implements SalaryCalculator {

    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.1;
    }
}


class InternSalaryCalculator implements SalaryCalculator {

    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 0.8;
    }
}


class FreelancerSalaryCalculator implements SalaryCalculator {

    @Override
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.5;
    }
}
