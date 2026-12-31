// JAVA COLLECTION
import java.util.ArrayList;
import java.util.Collections;
public class q7 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Karachi");
        cities.add("Lahore");
        cities.add("Islamabad");
        cities.add("Peshawar");
        for (String city : cities) {
            System.out.println(city);
        }
        cities.add("Quetta");
        cities.remove("Lahore");
        Collections.sort(cities);

        System.out.println(cities);
}
}