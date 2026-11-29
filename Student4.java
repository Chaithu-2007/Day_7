
public class Student4 {

    private int studentId;
    private String studentName;
    private String department;

    public Student4(int studentId, String studentName, String department) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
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

    public void display() {
        System.out.println(studentId + " " + studentName + " " + department);
    }
}