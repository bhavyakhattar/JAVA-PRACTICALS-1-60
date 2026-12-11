
package jdbcpracticals;

import java.util.*;
import java.util.stream.Collectors;

public class Practical56_57 {

    static class Student {

        String name;
        String course;
        double marks;

        Student(String name, String course, double marks) {
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        public String toString() {
            return name + "(" + marks + ")";
        }
    }

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
            new Student("Bhavya", "CSE", 85),
            new Student("Navya", "CSE", 90),
            new Student("Riya", "ECE", 35),
            new Student("Aman", "ECE", 75),
            new Student("Rahul", "CSE", 30)
        );

        // toList()

        System.out.println("Student Names: " +
            students.stream()
                .map(s -> s.name)
                .collect(Collectors.toList()));

        // toSet()

        System.out.println("Unique Courses: " +
            students.stream()
                .map(s -> s.course)
                .collect(Collectors.toSet()));

        // joining()

        System.out.println("Joined Names: " +
            students.stream()
                .map(s -> s.name)
                .collect(Collectors.joining(", ")));

        // groupingBy()

        Map<String, List<Student>> groups =
            students.stream()
                .collect(Collectors.groupingBy(s -> s.course));

        System.out.println("\nCourse-wise Students:");

        groups.forEach((course, list) ->
            System.out.println(course + ": " + list));

        // partitioningBy()

        Map<Boolean, List<Student>> partition =
            students.stream()
                .collect(Collectors.partitioningBy(
                    s -> s.marks >= 40));

        System.out.println("\nPassed: " + partition.get(true));
        System.out.println("Failed: " + partition.get(false));

        // counting()

        long count = students.stream()
                .collect(Collectors.counting());

        System.out.println("\nTotal Students: " + count);

        // Course-wise Counting

        System.out.println("Course-wise Count: " +
            students.stream().collect(
                Collectors.groupingBy(
                    s -> s.course, Collectors.counting())));

        // summarizingDouble()

        DoubleSummaryStatistics stats =
            students.stream().collect(
                Collectors.summarizingDouble(s -> s.marks));

        System.out.println("\nMarks Statistics:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Total: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}
