package task3;

public class Student extends Person {
    protected double grade;

    public Student(int id, String name, double grade) {
        super(id, name);
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public void showRole() {
        System.out.println(getName() + " is a Student");
    }
}
