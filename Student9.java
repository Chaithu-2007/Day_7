

public class Student9 {

    private int studentId;
    private String studentName;
    private String department;
    private int age;

    public Student9(int studentId, String studentName,
                    String department, int age) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void displayStudent() {

        System.out.println(
            studentId + "\t" +
            studentName + "\t" +
            department + "\t" +
            age
        );
    }
}
