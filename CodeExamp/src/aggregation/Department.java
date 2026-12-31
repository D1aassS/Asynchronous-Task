package aggregation;
public class Department {
    private final Teacher teacher;
    Department(Teacher teacher) {
        this.teacher = teacher;
    }
    void showTeacher() {
        System.out.println("Department teacher: " + teacher.getName());
    }
}
