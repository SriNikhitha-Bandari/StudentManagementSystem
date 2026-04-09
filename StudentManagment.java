import java.util.ArrayList;

class StudentManagement {
    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
    }

    void displayStudents() {
        for (Student s : students) {
            s.display();
        }
    }
}