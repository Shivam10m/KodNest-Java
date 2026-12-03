
import java.util.*;

public class TreeMapExample {

    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(1, "Shivam");
        tm.put(5, "Rohit");
        tm.put(3, "Manish");
        tm.put(2, "Rahul");
        tm.put(4, "Sachin");

        System.out.println(tm);
        for (Map.Entry<Integer, String> entry : tm.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

}
