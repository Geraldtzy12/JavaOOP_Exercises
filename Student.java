import java.util.*;

class Student { String name; public Student(String name) { this.name = name; } }
class Teacher { String name; public Teacher(String name) { this.name = name; } }
class SchoolClass { String name; public SchoolClass(String name) { this.name = name; } }

class School {
    List<Student> students = new ArrayList<>();
    List<Teacher> teachers = new ArrayList<>();
    List<SchoolClass> classes = new ArrayList<>();

    public void addStudent(Student s) { students.add(s); }
    public void removeStudent(String name) { students.removeIf(s -> s.name.equals(name)); }
    public void addTeacher(Teacher t) { teachers.add(t); }
    public void removeTeacher(String name) { teachers.removeIf(t -> t.name.equals(name)); }
    public void createClass(SchoolClass c) { classes.add(c); }
}

public class SchoolExample {
    public static void main(String[] args) {
        School sch = new School();
        sch.addStudent(new Student("John"));
        sch.addTeacher(new Teacher("Mrs. Smith"));
        sch.createClass(new SchoolClass("Math101"));
        System.out.println("Students: " + sch.students.size());
        System.out.println("Teachers: " + sch.teachers.size());
        System.out.println("Classes: " + sch.classes.size());
    }
}