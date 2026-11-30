
import java.util.*;

public class IteratorExample {

    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>(Arrays.asList("Shivam", "Anu", "Ravi", "Meena", "Shivam"));

        Iterator<String> it = names.iterator();

        while (it.hasNext()) {
            if (it.next().equals("Shivam")) {
                it.remove();
            }
            // else if (it.next().equals("Anu")) {
            //     it.add("Mayank");
            // } this part of code give error bcz it does not have add or set method in it
        }
        System.out.println(names);
    }
}
