package task3;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Person> people = new ArrayList<>();

        try {
            System.out.print("Enter student id: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter student grade: ");
            double grade = Double.parseDouble(scanner.nextLine());

            Student student = new Student(id, name, grade);
            people.add(student);

            System.out.print("Enter graduate student id: ");
            int gradId = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter graduate student name: ");
            String gradName = scanner.nextLine();

            System.out.print("Enter graduate student grade: ");
            double gradGrade = Double.parseDouble(scanner.nextLine());

            System.out.print("Enter research topic: ");
            String topic = scanner.nextLine();

            GraduateStudent graduateStudent = new GraduateStudent(gradId, gradName, gradGrade, topic);
            people.add(graduateStudent);

            System.out.println();
            System.out.println("Student List");

            for (Person person : people) {
                person.showRole();
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter numbers correctly.");
        }

        scanner.close();
    }
}
