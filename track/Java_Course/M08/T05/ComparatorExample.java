
import java.util.*;

public class ComparatorExample {

    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();

        studentList.add(new Student(80, "Amith", 13));
        studentList.add(new Student(50, "Mohan", 15));
        studentList.add(new Student(77, "Raman", 17));
        studentList.add(new Student(81, "Ankit", 12));
        studentList.add(new Student(89, "Yash", 11));

        System.out.println("Student List Before Sorting:");
        for (Student student : studentList) {
            System.out.println(student);
        }
        System.out.println();

        Comparator sortAlgo1 = new SortingAlgo();
        Collections.sort(studentList, sortAlgo1);
        System.out.println("Student List After Sorting Based on roll:");
        for (Student student : studentList) {
            System.out.println(student);
        }
        System.out.println();

        Comparator<Student> sortAlgo2 = new Comparator<Student>() {
            @Override
            public int compare(Student obj1, Student obj2) {
                return obj1.name.compareTo(obj2.name);
            }
        };
        Collections.sort(studentList, sortAlgo2);
        System.out.println("Student List After Sorting Based on names:");
        for (Student student : studentList) {
            System.out.println(student);
        }

    }
}

class Student {

    int roll;
    String name;
    int marks;

    public Student(int marks, String name, int roll) {
        this.marks = marks;
        this.name = name;
        this.roll = roll;
    }

    @Override
    public String toString() {
        return "Student{ " + "Roll: " + roll + ", Name: " + name + ", Marks: " + marks + " }";
    }
}

class SortingAlgo implements Comparator<Student> {

    @Override
    public int compare(Student obj1, Student obj2) {
        return obj1.roll - obj2.roll;
    }
}
