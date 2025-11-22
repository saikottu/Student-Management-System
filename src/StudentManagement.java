import java.io.*;
import java.util.*;

class Student {
    String name;
    int roll;
    String course;

    public Student(String name, int roll, String course) {
        this.name = name;
        this.roll = roll;
        this.course = course;
    }

    @Override
    public String toString() {
        return roll + "," + name + "," + course;
    }
}

public class StudentManagement {

    static final String FILE_NAME = "data/records.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No.");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(sc); break;
                case 4: updateStudent(sc); break;
                case 5: deleteStudent(sc); break;
                case 6: System.out.println("Exiting... Thank you!"); break;
                default: System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
    }

    // 1) Add Student
    public static void addStudent(Scanner sc) {
        try {
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(new Student(name, roll, course) + "\n");
            bw.close();

            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error while adding student!");
        }
    }

    // 2) View Students
    public static void viewStudents() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No records found!");
                return;
            }
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\n----- Student Records -----");
            System.out.println("Roll | Name | Course");
            System.out.println("---------------------------");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println(data[0] + " | " + data[1] + " | " + data[2]);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading records!");
        }
    }

    // 3) Search Student
    public static void searchStudent(Scanner sc) {
        try {
            System.out.print("Enter Roll No to Search: ");
            int roll = sc.nextInt();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == roll) {
                    System.out.println("Record Found: " + data[1] + " - " + data[2]);
                    found = true;
                    break;
                }
            }
            br.close();

            if (!found) System.out.println("Student not found!");
        } catch (Exception e) {
            System.out.println("Error searching student!");
        }
    }

    // 4) Update Student
    public static void updateStudent(Scanner sc) {
        try {
            System.out.print("Enter Roll No to Update: ");
            int roll = sc.nextInt();
            sc.nextLine();

            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No records found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            List<String> records = new ArrayList<>();
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == roll) {
                    found = true;
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Course: ");
                    String course = sc.nextLine();
                    records.add(roll + "," + name + "," + course);
                } else {
                    records.add(line);
                }
            }
            br.close();

            if (!found) {
                System.out.println("Student not found!");
                return;
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (String rec : records) bw.write(rec + "\n");
            bw.close();
            System.out.println("Record Updated Successfully!");

        } catch (Exception e) {
            System.out.println("Error updating record!");
        }
    }

    // 5) Delete Student
    public static void deleteStudent(Scanner sc) {
        try {
            System.out.print("Enter Roll No to Delete: ");
            int roll = sc.nextInt();

            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No records found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            List<String> records = new ArrayList<>();
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == roll) {
                    found = true;
                } else {
                    records.add(line);
                }
            }
            br.close();

            if (!found) {
                System.out.println("Student not found!");
                return;
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (String rec : records) bw.write(rec + "\n");
            bw.close();
            System.out.println("Record Deleted Successfully!");

        } catch (Exception e) {
            System.out.println("Error deleting record!");
        }
    }
}
