

public class StudentResult {

    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    public StudentResult(int studentId, String studentName,
                         String subject, int marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;

        if (marks >= 40) {
            this.result = "Pass";
        } else {
            this.result = "Fail";
        }
    }

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getSubject() {
        return subject;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;

        if (marks >= 40) {
            this.result = "Pass";
        } else {
            this.result = "Fail";
        }
    }

    public String getResult() {
        return result;
    }
}