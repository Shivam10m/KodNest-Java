
import java.util.*;

public class In_Built_ShuffleMethod {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);

        System.out.println("List Before Shuffling: " + list);

        Collections.shuffle(list);
        System.out.println("List After Shuffling: " + list);
    }
}
