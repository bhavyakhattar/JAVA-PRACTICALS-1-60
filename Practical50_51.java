
package jdbcpracticals;

import java.util.*;
import java.util.function.*;

public class Practical50_51 {

    static class Employee {

        int id;
        String name;
        double salary;

        Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public String toString() {
            return id + " " + name + " " + salary;
        }
    }

    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        list.add(new Employee(101, "Bhavya", 50000));
        list.add(new Employee(102, "Navya", 35000));
        list.add(new Employee(103, "Riya", 45000));

        // Anonymous Comparator

        list.sort(new Comparator<Employee>() {
            public int compare(Employee a, Employee b) {
                return Double.compare(a.salary, b.salary);
            }
        });

        System.out.println("Anonymous Comparator:");
        list.forEach(System.out::println);

        // Lambda Expression

        list.sort((a, b) -> Double.compare(b.salary, a.salary));

        System.out.println("\nLambda Comparator:");
        list.forEach(System.out::println);

        // Predicate

        Predicate<Employee> highSalary =
                e -> e.salary > 40000;

        System.out.println("\nEmployees with Salary Above 40000:");

        for (Employee e : list) {
            if (highSalary.test(e)) {
                System.out.println(e);
            }
        }

        // Function

        Function<Employee, String> getName =
                e -> e.name.toUpperCase();

        System.out.println("\nUppercase Names:");

        for (Employee e : list) {
            System.out.println(getName.apply(e));
        }

        // Consumer

        Consumer<Employee> display =
                e -> System.out.println(e.name + ": " + e.salary);

        System.out.println("\nConsumer Output:");
        list.forEach(display);

        // Supplier

        Supplier<Employee> supplier =
                () -> new Employee(104, "Aman", 55000);

        System.out.println("\nSupplier Output:");
        System.out.println(supplier.get());

        // Method Reference

        System.out.println("\nMethod Reference:");
        list.forEach(System.out::println);
    }
}
