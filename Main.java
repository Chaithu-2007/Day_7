class Main {

    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();

        Student s1 = new Student(
            101, "Chaithanya", 20, "AI&DS", "chaithanya@gmail.com"
        );

        Student s2 = new Student(
            102, "Bhavana", 21, "CSE", "bhavana@gmail.com"
        );

        Student s3 = new Student(
            103, "Vaishnavi", 20, "ECE", "vaishnavi@gmail.com"
        );

        dao.insertStudent(s1);

        dao.insertStudent(s2);

        dao.insertStudent(s3);

        dao.displayStudents();
    }
}