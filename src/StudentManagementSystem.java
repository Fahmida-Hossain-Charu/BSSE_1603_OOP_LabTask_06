import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Student> allStudents = new ArrayList<>();
        Set<Student> courseEnrolled = new HashSet<>();
        Map<Integer, Student> studentMap = new HashMap<>();


        Student s1 = new Student(101, "Charu", "CSE");
        Student s2 = new Student(102, "Fahmida", "EEE");
        Student s3 = new Student(103, "Promi", "BBA");
        Student s4 = new Student(104, "Ayesha", "CSE");
        Student s5 = new Student(105, "Fardina", "LAW");

        allStudents.add(s1);
        allStudents.add(s2);
        allStudents.add(s3);
        allStudents.add(s4);
        allStudents.add(s5);


        for (Student s : allStudents) {
            studentMap.put(s.getStudentId(), s);
        }

        int choice;
        do {
            System.out.println("\n===== Student Management Menu =====");
            System.out.println("1. Show all students");
            System.out.println("2. Add a student at a specific index");
            System.out.println("3. Remove a student by index");
            System.out.println("4. Enroll students in a course (without duplicates)");
            System.out.println("5. Try to enroll a duplicate student (by ID)");
            System.out.println("6. Check if a student is enrolled in course");
            System.out.println("7. Show enrolled course students (HashSet)");
            System.out.println("8. Search student by ID (HashMap)");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nAll Students:");
                    for (Student student : allStudents) {
                        System.out.println(student);
                    }
                    break;

                case 2:
                    System.out.print("Enter index to insert student: ");
                    int index = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter student major: ");
                    String major = sc.nextLine();
                    Student newStudent = new Student(id, name, major);
                    if (index >= 0 && index <= allStudents.size()) {
                        allStudents.add(index, newStudent);
                        studentMap.put(id, newStudent);
                        System.out.println("Student inserted at index " + index);
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 3:
                    System.out.print("Enter index to remove: ");
                    int removeIndex = sc.nextInt();
                    if (removeIndex >= 0 && removeIndex < allStudents.size()) {
                        Student removed = allStudents.remove(removeIndex);
                        studentMap.remove(removed.getStudentId());
                        System.out.println("Removed student: " + removed);
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 4:
                    System.out.println("Enrolling students (s1, s2, s3)...");
                    courseEnrolled.add(s1);
                    courseEnrolled.add(s2);
                    courseEnrolled.add(s3);
                    System.out.println("Enrolled successfully.");
                    break;

                case 5:
                    System.out.println("Trying to enroll duplicate student with ID 102 (different object)...");
                    Student duplicate = new Student(102, "Raha", "EEE");
                    boolean added = courseEnrolled.add(duplicate);
                    System.out.println("Was duplicate added? " + added);
                    break;
                case 6:
                    System.out.print("Enter ID to check enrollment: ");
                    int checkId = sc.nextInt();
                    Student checkStudent = studentMap.get(checkId);
                    if (checkStudent != null) {
                        boolean isEnrolled = courseEnrolled.contains(checkStudent);
                        System.out.println("Is student enrolled? " + isEnrolled);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 7:
                    System.out.println("\nEnrolled Students (HashSet):");
                    for (Student student : courseEnrolled) {
                        System.out.println(student);
                    }
                    System.out.println("Note: HashSet does not preserve insertion order.");
                    break;

                case 8:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    Student found = studentMap.get(searchId);
                    if (found != null) {
                        System.out.println("Student found: " + found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 9:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }


        } while (choice != 9);

        sc.close();
    }
}
