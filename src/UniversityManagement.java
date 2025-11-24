import java.util.ArrayList;

public class UniversityManagement {

    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        Student s1 = new Student("Abul Kalam", "abul@example.com", "Computer Science", 60);
        Student s2 = new Student("Abdul Jabbar", "abdul@example.com", "History", 30);

        Faculty f1 = new Faculty("Sohel Khan", "sohel@example.com", "Math", 75000);

        people.add(s1);
        people.add(s2);
        people.add(f1);

        for (Person p : people) {

            System.out.println("ID: " + p.getID() + ", Name: " + p.getName());

            if (p instanceof Student) {
                System.out.println(p.toString());
                System.out.println("----------------------");
            }

            if (p instanceof Faculty) {
                ((Faculty) p).assignCourse("Object-Oriented Design");
                System.out.println("----------------------");
            }
        }
    }
}
