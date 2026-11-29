
import java.util.*;



public class Main18 {

    static StudentDAO9 dao = new StudentDAO9();

    static ArrayList<Student9> studentList = new ArrayList<>();

    static ArrayList<StudentMarks> marksList = new ArrayList<>();

    static HashSet<String> departments = new HashSet<>();

    static HashMap<Integer, String> studentMap = new HashMap<>();

    static TreeSet<Integer> uniqueMarks = new TreeSet<>();

    public static void loadData() {

        studentList = dao.getAllStudents();

        marksList = dao.getAllMarks();

        departments.clear();
        studentMap.clear();
        uniqueMarks.clear();

        for (Student9 s : studentList) {

            departments.add(s.getDepartment());

            studentMap.put(
                s.getStudentId(),
                s.getStudentName()
            );
        }

        for (StudentMarks sm : marksList) {

            uniqueMarks.add(sm.getMarks());
        }
    }

    public static void displayAllStudents() {

        System.out.println("\nALL STUDENT DETAILS");

        System.out.println(
            "ID\tName\t\tDepartment\tAge"
        );

        for (Student9 s : studentList) {

            s.displayStudent();
        }
    }

    public static void searchStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");

        int id = sc.nextInt();

        if (studentMap.containsKey(id)) {

            System.out.println(
                "Student Found: " + studentMap.get(id)
            );

        } else {

            System.out.println("Student Not Found");
        }
    }

    public static void displayDepartments() {

        System.out.println("\nUNIQUE DEPARTMENTS");

        for (String department : departments) {

            System.out.println(department);
        }
    }

    public static void displayUniqueMarks() {

        System.out.println("\nUNIQUE MARKS IN ASCENDING ORDER");

        for (int mark : uniqueMarks) {

            System.out.println(mark);
        }
    }

    public static void calculateAverage() {

        if (marksList.isEmpty()) {

            System.out.println("No marks available");

            return;
        }

        int total = 0;

        for (StudentMarks sm : marksList) {

            total += sm.getMarks();
        }

        double average =
            (double) total / marksList.size();

        System.out.println("Total Marks: " + total);

        System.out.println(
            "Number of Subject Records: " + marksList.size()
        );

        System.out.println("Average Marks: " + average);
    }

    public static void displayAbove80() {

        System.out.println("\nSTUDENTS WHO SCORED ABOVE 80");

        boolean found = false;

        for (StudentMarks sm : marksList) {

            if (sm.getMarks() > 80) {

                String name =
                    studentMap.get(sm.getStudentId());

                System.out.println(
                    "Student ID: " + sm.getStudentId() +
                    ", Name: " + name +
                    ", Subject: " + sm.getSubject() +
                    ", Marks: " + sm.getMarks()
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println("No marks above 80");
        }
    }

    public static void addStudent(Scanner sc) {

        System.out.print("Enter Student ID: ");

        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Student Name: ");

        String name = sc.nextLine();

        System.out.print("Enter Department: ");

        String department = sc.nextLine();

        System.out.print("Enter Age: ");

        int age = sc.nextInt();

        Student9 s =
            new Student9(id, name, department, age);

        if (dao.insertStudent(s)) {

            System.out.println("Student Added Successfully");

            loadData();

        } else {

            System.out.println("Student Insertion Failed");
        }
    }

    public static void addStudentMarks(Scanner sc) {

        System.out.print("Enter Mark ID: ");

        int markId = sc.nextInt();

        System.out.print("Enter Student ID: ");

        int studentId = sc.nextInt();

        sc.nextLine();

        if (!studentMap.containsKey(studentId)) {

            System.out.println("Student ID Not Found");

            return;
        }

        System.out.print("Enter Subject: ");

        String subject = sc.nextLine();

        System.out.print("Enter Marks: ");

        int marks = sc.nextInt();

        if (marks < 0 || marks > 100) {

            System.out.println(
                "Marks must be between 0 and 100"
            );

            return;
        }

        StudentMarks sm =
            new StudentMarks(markId, studentId, subject, marks);

        if (dao.insertMarks(sm)) {

            System.out.println("Marks Added Successfully");

            loadData();

        } else {

            System.out.println("Marks Insertion Failed");
        }
    }

    public static void updateStudentMarks(Scanner sc) {

        System.out.print("Enter Mark ID: ");

        int markId = sc.nextInt();

        System.out.print("Enter New Marks: ");

        int newMarks = sc.nextInt();

        if (newMarks < 0 || newMarks > 100) {

            System.out.println(
                "Marks must be between 0 and 100"
            );

            return;
        }

        if (dao.updateMarks(markId, newMarks)) {

            System.out.println("Marks Updated Successfully");

            loadData();

        } else {

            System.out.println(
                "Mark ID Not Found or Update Failed"
            );
        }
    }

    public static void deleteStudent(Scanner sc) {

        System.out.print("Enter Student ID to Delete: ");

        int id = sc.nextInt();

        if (dao.deleteStudent(id)) {

            System.out.println("Student Deleted Successfully");

            loadData();

        } else {

            System.out.println("Student Not Found");
        }
    }

    public static void generateReport() {

        System.out.println(
            "\n========== STUDENT ACADEMIC REPORT =========="
        );

        for (Student9 s : studentList) {

            int total = 0;

            int count = 0;

            System.out.println(
                "\nStudent ID: " + s.getStudentId()
            );

            System.out.println(
                "Student Name: " + s.getStudentName()
            );

            System.out.println(
                "Department: " + s.getDepartment()
            );

            System.out.println("Age: " + s.getAge());

            System.out.println("\nSubject-wise Marks:");

            for (StudentMarks sm : marksList) {

                if (sm.getStudentId() == s.getStudentId()) {

                    System.out.println(
                        sm.getSubject() + " : " + sm.getMarks()
                    );

                    total += sm.getMarks();

                    count++;
                }
            }

            if (count > 0) {

                double average =
                    (double) total / count;

                System.out.println("Total Marks: " + total);

                System.out.println(
                    "Average Marks: " + average
                );

                if (average >= 80) {

                    System.out.println(
                        "Performance: Excellent"
                    );

                } else if (average >= 60) {

                    System.out.println(
                        "Performance: Good"
                    );

                } else if (average >= 40) {

                    System.out.println(
                        "Performance: Average"
                    );

                } else {

                    System.out.println(
                        "Performance: Needs Improvement"
                    );
                }

            } else {

                System.out.println("No marks available");
            }
        }

        System.out.println(
            "\n============================================="
        );
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        loadData();

        int choice;

        do {

            System.out.println(
                "\n===== STUDENT ACADEMIC MANAGEMENT ====="
            );

            System.out.println("1. Display All Students");

            System.out.println("2. Search Student Using HashMap");

            System.out.println("3. Display Unique Departments");

            System.out.println("4. Display Unique Marks");

            System.out.println("5. Calculate Average Marks");

            System.out.println("6. Display Students Scoring Above 80");

            System.out.println("7. Add New Student");

            System.out.println("8. Add Student Marks");

            System.out.println("9. Update Student Marks");

            System.out.println("10. Delete Student");

            System.out.println(
                "11. Generate Complete Academic Report"
            );

            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAllStudents();
                    break;

                case 2:
                    searchStudent(sc);
                    break;

                case 3:
                    displayDepartments();
                    break;

                case 4:
                    displayUniqueMarks();
                    break;

                case 5:
                    calculateAverage();
                    break;

                case 6:
                    displayAbove80();
                    break;

                case 7:
                    addStudent(sc);
                    break;

                case 8:
                    addStudentMarks(sc);
                    break;

                case 9:
                    updateStudentMarks(sc);
                    break;

                case 10:
                    deleteStudent(sc);
                    break;

                case 11:
                    generateReport();
                    break;

                case 12:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 12);

        sc.close();
    }
}
