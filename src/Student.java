import java.util.ArrayList;

public class Student {
    private int id;
   private String name;
   private String course;
   private int age;
    public Student(int id,String name,String course,int age){
        this.id = id;
        this.name=name;
        this.course = course;
        this.age=age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name + ", Age=" + age + ", Course=" + course + "]";
    }
}
class SMS {
    ArrayList<Student> students = new ArrayList<>();

    public void addstudent(Student student) {
        this.students.add(student);
    }

    // View All Students (Formatted Output)
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students found.");
        } else {
            System.out.println("------------------------------------------------");
            System.out.printf("%-8s %-15s %-8s %-20s%n", "ID", "NAME", "AGE", "COURSE");
            System.out.println("------------------------------------------------");
            for (Student s : students) {
                System.out.printf("%-8d %-15s %-8d %-20s%n",
                        s.getId(), s.getName(), s.getAge(), s.getCourse());
            }
            System.out.println("------------------------------------------------");
        }
    }
    public Student searchById(int Id){
        for (Student s:students){
            if (s.getId()==Id){
                return s;
            }
        }
        return null;
    }
    // Update Student
    public void updateStudent(int id, String newName, int newAge, String newCourse) {
        Student s = searchById(id);
        if (s != null) {
            s.setName(newName);
            s.setAge(newAge);
            s.setCourse(newCourse);
            System.out.println("✅ Student updated successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }
    }

    // Delete Student
    public void deleteStudent(int id) {
        Student s = searchById(id);
        if (s != null) {
            students.remove(s);
            System.out.println("🗑️ Student deleted successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }
    }
}



