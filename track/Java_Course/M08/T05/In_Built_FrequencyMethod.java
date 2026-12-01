
import java.util.ArrayList;
import java.util.Collections;

public class In_Built_FrequencyMethod {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(80);
        list.add(50);
        list.add(80);
        list.add(70);
        list.add(80);

        System.out.println("List: " + list);
        ;
        System.out.println("Frequency of 80 in list is: " + Collections.frequency(list, 80));
    }
}
