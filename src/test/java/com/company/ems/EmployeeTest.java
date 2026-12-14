package com.company.ems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class EmployeeTest {
    private static final double DELTA = 0.001;

    // annual salary

    @Test
    void annualSalaryIsTwelveTimesMonthly() {
        Employee e = new Employee("Ali Khan", 50_000);
        assertEquals(600_000, e.calculateAnnualSalary(), DELTA);
    }

    @Test
    void annualSalaryForHighEarner() {
        Employee e = new Employee("Usman Tariq", 150_000);
        assertEquals(1_800_000, e.calculateAnnualSalary(), DELTA);
    }

    // bonus under 100000 gets 10 percent

    @Test
    void bonusIsTenPercentBelowThreshold() {
        Employee e = new Employee("Ali Khan", 80_000);
        assertEquals(8_000, e.calculateBonus(), DELTA);
    }

    @Test
    void bonusIsTenPercentJustBelowThreshold() {
        Employee e = new Employee("Hira Malik", 99_999);
        assertEquals(9_999.9, e.calculateBonus(), DELTA);
    }

    // bonus from 100000 up gets 15 percent

    @Test
    void bonusIsFifteenPercentAtExactlyThreshold() {
        Employee e = new Employee("Sara Ahmed", 100_000);
        assertEquals(15_000, e.calculateBonus(), DELTA);
    }

    @Test
    void bonusIsFifteenPercentAboveThreshold() {
        Employee e = new Employee("Usman Tariq", 200_000);
        assertEquals(30_000, e.calculateBonus(), DELTA);
    }

    // invalid salary values

    @Test
    void zeroSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Bilal Shah", 0));
    }

    @Test
    void negativeSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Bilal Shah", -25_000));
    }

    @Test
    void nanSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("Bilal Shah", Double.NaN));
    }

    @Test
    void infiniteSalaryIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Employee("Bilal Shah", Double.POSITIVE_INFINITY));
    }

    // invalid name

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee("  ", 50_000));
    }

    @Test
    void nullNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Employee(null, 50_000));
    }
}
