
import java.util.*;

public class CollectionsExample {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(40);
        numbers.add(30);
        numbers.add(50);
        numbers.add(20);
        numbers.add(10);

        System.out.println("Before Sorting....");
        System.out.println(numbers);

        System.out.println("After Sorting....");
        Collections.sort(numbers);
        System.out.println(numbers);

        System.out.println(Collections.min(numbers));
        System.out.println(Collections.max(numbers));

    }
}
