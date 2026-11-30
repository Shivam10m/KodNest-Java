
import java.util.ArrayDeque;
import java.util.Deque;

public class StackExampleUsingDeque {

    public static void main(String[] args) {
        Deque stack = new ArrayDeque();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        System.out.println(stack);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

    }
}
