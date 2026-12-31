// CONSTRUCTORS
class sheraz{
    String route;  
    int fare;

    sheraz(){
        route = "Checkpost6 to Tower";  
        fare = 110;
    }
    sheraz(String route, int fare){
        this.route = route;
        this.fare = fare;
    }

    void display(){
        System.out.println("Route is"+ route);
        System.out.println("fare is:"+ fare);
    }

}
public class q4 {
    public static void main(String[] args) {
        sheraz p1 = new sheraz();
        p1.display();
        sheraz p2 = new sheraz("Sofora to bolten",90);
        p2.display();
    }
}
