// SEREIALIZATION and DESERIALIZATION
import java.io.*;

class Student implements Serializable {
    String name;
    int rollNo;
    double cgpa;

    Student(String name, int rollNo, double cgpa) {
        this.name = name;
        this.rollNo = rollNo;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println(name + " " + rollNo + " " + cgpa);
    }
}

public class q10 {
    public static void main(String[] args) {

        // Serialization: Save object
        Student s1 = new Student("Ali", 101, 3.5);

        try {
            ObjectOutputStream out =
                new ObjectOutputStream(new FileOutputStream("student.dat"));

            out.writeObject(s1);
            out.close();

            System.out.println("Object Saved!");
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // Deserialization: Load object
        try {
            ObjectInputStream in =
                new ObjectInputStream(new FileInputStream("student.dat"));

            Student s2 = (Student) in.readObject();
            s2.display();

            in.close();
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
