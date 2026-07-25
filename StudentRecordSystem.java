import java.util.*;

// Class representing a Student
class Student {
    private int rollNo;
    private String name;
    private double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format("Roll No: %-5d | Name: %-15s | Marks: %.2f", rollNo, name, marks);
    }
}

// Management System handling CRUD Operations
class StudentManager {
    private List<Student> studentList;
    private Map<Integer, Student> studentMap;

    public StudentManager() {
        studentList = new ArrayList<>();
        studentMap = new HashMap<>();
    }

    // 1. Add Student
    public void addStudent(int rollNo, String name, double marks) {
        if (studentMap.containsKey(rollNo)) {
            System.out.println("❌ Error: Student with Roll No " + rollNo + " already exists!");
            return;
        }
        Student student = new Student(rollNo, name, marks);
        studentList.add(student);
        studentMap.put(rollNo, student);
        System.out.println("✅ Student added successfully!");
    }

    // 2. Update Student
    public void updateStudent(int rollNo, String newName, double newMarks) {
        if (!studentMap.containsKey(rollNo)) {
            System.out.println("❌ Error: Student with Roll No " + rollNo + " not found.");
            return;
        }
        Student student = studentMap.get(rollNo);
        student.setName(newName);
        student.setMarks(newMarks);
        System.out.println("✅ Student details updated successfully!");
    }

    // 3. Search Student (O(1) using HashMap)
    public void searchStudent(int rollNo) {
        if (studentMap.containsKey(rollNo)) {
            System.out.println("\n🔍 Record Found:");
            System.out.println(studentMap.get(rollNo));
        } else {
            System.out.println("❌ Student with Roll No " + rollNo + " not found.");
        }
    }

    // 4. Delete Student
    public void deleteStudent(int rollNo) {
        if (!studentMap.containsKey(rollNo)) {
            System.out.println("❌ Error: Student with Roll No " + rollNo + " not found.");
            return;
        }
        Student student = studentMap.remove(rollNo);
        studentList.remove(student);
        System.out.println("✅ Student record removed successfully!");
    }

    // 5. Display All Students
    public void displayAll() {
        if (studentList.isEmpty()) {
            System.out.println("⚠️ No student records available.");
            return;
        }
        System.out.println("\n--- 📋 ALL STUDENT RECORDS ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }
}

// Main Class
public class StudentRecordSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n=================================");
            System.out.println(" STUDENT RECORD MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int addRoll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String addName = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    double addMarks = sc.nextDouble();
                    manager.addStudent(addRoll, addName, addMarks);
                    break;

                case 2:
                    System.out.print("Enter Roll Number to Update: ");
                    int upRoll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String upName = sc.nextLine();
                    System.out.print("Enter New Marks: ");
                    double upMarks = sc.nextDouble();
                    manager.updateStudent(upRoll, upName, upMarks);
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = sc.nextInt();
                    manager.searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to Delete: ");
                    int delRoll = sc.nextInt();
                    manager.deleteStudent(delRoll);
                    break;

                case 5:
                    manager.displayAll();
                    break;

                case 6:
                    System.out.println("Exiting System... Thank you!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
}