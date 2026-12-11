
package jdbcpracticals;

import java.util.*;
import java.io.*;

public class Practical58_60 {

    // Generic Class

    static class Box<T> {

        private T value;

        void store(T value) {
            this.value = value;
        }

        T get() {
            return value;
        }
    }

    static class Student {

        int id;
        String name;
        double marks;

        Student(int id, String name, double marks) {
            this.id = id;
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return id + "," + name + "," + marks;
        }
    }

    public static void main(String[] args) {

        // Generics Demonstration

        Box<String> stringBox = new Box<>();
        stringBox.store("Hello Java");

        Box<Integer> intBox = new Box<>();
        intBox.store(100);

        Box<Student> studentBox = new Box<>();
        studentBox.store(new Student(101, "Bhavya", 85));

        System.out.println("String Box: " + stringBox.get());
        System.out.println("Integer Box: " + intBox.get());
        System.out.println("Student Box: " + studentBox.get());

        ArrayList<Student> students = new ArrayList<>();
        HashSet<Integer> ids = new HashSet<>();

        try {

            // Create Input CSV if it does not exist

            File file = new File("students.csv");

            if (!file.exists()) {

                try (BufferedWriter bw =
                        new BufferedWriter(new FileWriter(file))) {

                    bw.write("101,Bhavya,85");
                    bw.newLine();

                    bw.write("102,Navya,90");
                    bw.newLine();

                    bw.write("103,Riya,75");
                    bw.newLine();
                }
            }

            // Read CSV

            try (BufferedReader br =
                    new BufferedReader(new FileReader(file))) {

                String line;

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",", -1);

                    try {

                        if (data.length != 3) {
                            throw new IllegalArgumentException();
                        }

                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        double marks =
                                Double.parseDouble(data[2].trim());

                        if (id <= 0 || name.isEmpty() ||
                                !Double.isFinite(marks) ||
                                marks < 0 || marks > 100 ||
                                ids.contains(id)) {

                            throw new IllegalArgumentException();
                        }

                        students.add(new Student(id, name, marks));
                        ids.add(id);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid Record: " + line);
                    }
                }
            }

            System.out.println("\nRecords Read from CSV:");

            for (Student s : students) {
                System.out.println(s);
            }

            // Search and Update

            boolean found = false;

            for (Student s : students) {

                if (s.id == 101) {

                    System.out.println("\nStudent Found: " + s);

                    s.marks = 95;

                    System.out.println("Updated Student: " + s);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Student Not Found");
            }

            // Write Updated CSV

            try (BufferedWriter bw =
                    new BufferedWriter(
                        new FileWriter("updated_students.csv"))) {

                for (Student s : students) {
                    bw.write(s.toString());
                    bw.newLine();
                }
            }

            System.out.println("\nUpdated Records:");

            for (Student s : students) {
                System.out.println(s);
            }

            System.out.println("\nFile Written Successfully!");
            System.out.println("Output File: updated_students.csv");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
