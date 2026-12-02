
import java.util.*;

public class LinkedHashMapExample {

    public static void main(String[] args) {
        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();

        lhm.put(1, "Shivam");
        lhm.put(5, "Rohit");
        lhm.put(3, "Manish");
        lhm.put(2, "Rahul");
        lhm.put(4, "Sachin");

        System.out.println(lhm);
        for (Map.Entry<Integer, String> entry : lhm.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
}
