package com.company.ems;

import java.util.List;

// small demo so the packaged jar has something to run

public class EmployeeApp {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Ali Khan", 85_000),
                new Employee("Sara Ahmed", 100_000),
                new Employee("Usman Tariq", 150_000));

        System.out.printf("%-12s %12s %14s %10s%n", "Name", "Monthly", "Annual", "Bonus");
        for (Employee e : employees) {
            System.out.printf("%-12s %12.0f %14.0f %10.0f%n", e.getName(), e.getMonthlySalary(),
                    e.calculateAnnualSalary(), e.calculateBonus());
        }
    }
}
