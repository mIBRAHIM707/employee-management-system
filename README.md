# Employee Management System

SE423 Lab 11. A small Maven project that stores employee records and works out annual salary and bonus, tested with JUnit 5 and built by GitHub Actions on every push and pull request to `main`.

- Annual salary = monthly salary x 12
- Bonus = 10% of monthly salary under Rs. 100,000, 15% from Rs. 100,000 up
- A salary of zero, below zero, NaN or infinity throws `IllegalArgumentException`

Build locally:

```
mvn clean
mvn compile
mvn test
mvn package
java -jar target/employee-management-system-1.0.0.jar
```
