// CLASS OBJECTS
class Student{
    String name;
    int roll_no;

    void display(){
        System.out.println("Name:"+name+"\nRoll No:"+ roll_no);
    }
}


public class q1 {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Muhammad Shahaan Rashid";
        s1.roll_no = 15;
        s1.display();
        Student s2 = new Student();
        s2.name = "Moosa but";
        s2.roll_no = 7;
        s2.display();
    }
}