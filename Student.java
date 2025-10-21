package ro.emanuel.student.pojo.Student;

public class Student {
    private int id;
    private String name;
    private String city;
    private int grade;

    public Student(int id, String name, String city, int grade) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.grade = grade;
    }

    public Student(String name, String city, int grade) {
        this.name = name;
        this.city = city;
        this.grade = grade;
    }

    public Student() {}

    // Getteri și setteri
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}
