package aggregation;
public class Main {
    public static void main(String[] args) {
        Teacher teacher = new Teacher("Dias");
        Department department = new Department(teacher);
        department.showTeacher();
        department = null;
        System.out.println("Teacher still exists: " + teacher.getName());
    }
}
