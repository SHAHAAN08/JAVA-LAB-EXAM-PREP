// OBJECT GARBAGE COLLECTION
class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class q5 {
    public static void main(String[] args) {

        Student s1 = new Student("Ali");

        s1 = null; // Object becomes eligible for GC

    }
}