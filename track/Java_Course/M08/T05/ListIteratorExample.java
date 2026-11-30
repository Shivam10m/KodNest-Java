
import java.util.*;

public class ListIteratorExample {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        ListIterator<Integer> it = numbers.listIterator();

        System.out.println("Traversing element in Forward Direction");
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.println("Traversing element in Backward Direction");
        while (it.hasPrevious()) {
            System.out.print(it.previous() + " ");
        }
    }
}
