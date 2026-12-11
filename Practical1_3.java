
package jdbcpracticals;

import java.util.*;

public class Practical1_3 {

    static class Student {
        int rollNo;
        String name;
        double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }

        public String toString() {
            return rollNo + "\t" + name + "\t" + marks;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        HashSet<Integer> ids = new HashSet<>();
        HashMap<Integer, Student> map = new HashMap<>();

        int choice;

        do {
            System.out.println("\n--- Student Record Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    if (ids.contains(roll)) {
                        System.out.println("Duplicate Roll No!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(roll, name, marks);

                    list.add(s);
                    ids.add(roll);
                    map.put(roll, s);

                    System.out.println("Student Added Successfully!");
                    break;
                }

                case 2: {
                    System.out.println("Roll No\tName\tMarks");

                    for (Student s : list) {
                        System.out.println(s);
                    }

                    break;
                }

                case 3: {
                    System.out.print("Enter Roll No to Search: ");
                    int roll = sc.nextInt();

                    if (map.containsKey(roll)) {
                        System.out.println(map.get(roll));
                    } else {
                        System.out.println("Student Not Found!");
                    }

                    break;
                }

                case 4: {
                    System.out.print("Enter Roll No to Update: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    Student s = map.get(roll);

                    if (s != null) {
                        System.out.print("Enter New Name: ");
                        s.name = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        s.marks = sc.nextDouble();

                        System.out.println("Student Updated Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }

                    break;
                }

                case 5: {
                    System.out.print("Enter Roll No to Delete: ");
                    int roll = sc.nextInt();

                    Student s = map.remove(roll);

                    if (s != null) {
                        list.remove(s);
                        ids.remove(roll);

                        System.out.println("Student Deleted Successfully!");
                    } else {
                        System.out.println("Student Not Found!");
                    }

                    break;
                }

                case 6: {
                    list.sort(Comparator.comparingDouble(s -> s.marks));

                    System.out.println("Students Sorted by Marks:");
                    System.out.println("Roll No\tName\tMarks");

                    for (Student s : list) {
                        System.out.println(s);
                    }

                    break;
                }

                case 7:
                    System.out.println("Program Exited!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}

