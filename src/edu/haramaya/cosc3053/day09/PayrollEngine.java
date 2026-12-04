
package edu.haramaya.cosc3053.day09;

public class PayrollEngine {

    // PARENT CLASS
    public static abstract class Employee {

        private final String id;
        private final String name;

        public Employee(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public abstract double calculatePay();
    }

    // TODO 9.1: Full-time employee
    public static class FullTimeEmployee extends Employee {

        private double monthlySalary;

        public FullTimeEmployee(
                String id, String name, double monthlySalary) {

            super(id, name);
            this.monthlySalary = monthlySalary;
        }

        @Override
        public double calculatePay() {
            return monthlySalary;
        }
    }

    // TODO 9.2: Contract employee
    public static class ContractEmployee extends Employee {

        private double hourlyRate;
        private double hoursWorked;

        public ContractEmployee(
                String id, String name,
                double hourlyRate, double hoursWorked) {

            super(id, name);
            this.hourlyRate = hourlyRate;
            this.hoursWorked = hoursWorked;
        }

        @Override
        public double calculatePay() {
            return hourlyRate * hoursWorked;
        }
    }

    // TODO 9.3: Polymorphic payroll processor
    public static void processPayroll(Employee[] employees) {

        for (Employee employee : employees) {

            System.out.println("Employee: " + employee.getName());

            System.out.println("ID: " + employee.getId());

            System.out.println("Pay: $" + employee.calculatePay());

            System.out.println("--------------------");
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        System.out.println("Day 09 Payroll Hierarchy Challenge");
    }
}
