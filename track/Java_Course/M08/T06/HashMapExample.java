
import java.util.*;

public class HashMapExample {

    public static void main(String[] args) {
        HashMap<Integer, Student> hm = new HashMap<>();
        Student s1 = new Student(1, "Shivam", 90);
        Student s2 = new Student(2, "Rohit", 92.5);
        Student s3 = new Student(3, "Aman", 80.5);
        Student s4 = new Student(4, "Sumit", 75.6);
        Student s5 = new Student(5, "Raman", 33.5);

        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        hm.put(4, s4);
        hm.put(4, s5);

        System.out.println(hm);

        Set keys = hm.keySet();
        System.out.println("Keys Set...");
        Iterator itr1 = keys.iterator();
        while (itr1.hasNext()) {
            System.out.println(itr1.next());
        }
        System.out.println();

        Collection values = hm.values();
        System.out.println("Values...");
        Iterator itr2 = values.iterator();
        while (itr2.hasNext()) {
            System.out.println(itr2.next());
        }
        System.out.println();

        Set keyValues = hm.entrySet();
        System.out.println("Key-Values...");
        Iterator itr3 = keyValues.iterator();
        while (itr3.hasNext()) {
            System.out.println(itr3.next());
        }
        System.out.println();

        System.out.println(hm.containsKey(3));
        System.out.println(hm.containsKey(20));

        System.out.println(hm.get(20));

    }
}

class Student {

    int roll;
    String name;
    double marks;

    public Student(int roll, String name, double marks) {
        this.marks = marks;
        this.name = name;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}
