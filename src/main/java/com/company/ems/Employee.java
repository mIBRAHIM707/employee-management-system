package com.company.ems;

// Lab 11 employee record with annual salary and bonus

public class Employee {
    static final double BONUS_THRESHOLD = 100_000;
    static final double LOW_BONUS_RATE = 0.10;
    static final double HIGH_BONUS_RATE = 0.20;

    private final String name;
    private final double monthlySalary;

    public Employee(String name, double monthlySalary) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        if (Double.isNaN(monthlySalary) || Double.isInfinite(monthlySalary) || monthlySalary <= 0) {
            throw new IllegalArgumentException("Monthly salary must be a number greater than zero");
        }
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    // 10 percent of monthly salary under 100000 and 15 percent from 100000 up
    public double calculateBonus() {
        double rate = monthlySalary < BONUS_THRESHOLD ? LOW_BONUS_RATE : HIGH_BONUS_RATE;
        return monthlySalary * rate;
    }
}
