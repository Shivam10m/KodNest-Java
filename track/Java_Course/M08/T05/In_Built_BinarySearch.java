
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class In_Built_BinarySearch {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);

        System.out.println("List ELements: " + list);

        System.out.print("Enter number to Search in list: ");
        int target = scan.nextInt();

        //When we use Collections.binarySearch() and the element is not found, Java returns a negative value instead of simply returning -1.
        // It follows the formula -(insertion point) - 1.
        // The insertion point is the index where the element should be inserted to maintain the sorted order.
        // This helps us identify where the missing element should be placed in the list.
        int index = Collections.binarySearch(list, target);
        System.out.println(index);
    }
}
