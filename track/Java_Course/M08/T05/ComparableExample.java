
import java.util.*;

public class ComparableExample {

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

        // Collections.sort(studentList); // normal sort method throws ClassCastException
        Collections.sort(studentList); // But after overriding compareTo() method sort method sort the objects based on the overriden data
        System.out.println("Student List After Sorting:");
        for (Student student : studentList) {
            System.out.println(student);
        }

    }
}

class Student implements Comparable<Student> {
//Comparable is used for natural ordering means providing default sorting order fro the specific class.

    int roll;
    String name;
    int marks;

    public Student(int marks, String name, int roll) {
        this.marks = marks;
        this.name = name;
        this.roll = roll;
    }

    @Override
    public int compareTo(Student obj) {
        return this.roll - obj.roll;
    }

    // @Override
    // public int compareTo(Student obj) {
    //     if (this.roll > obj.roll) {
    //         return 1;
    //     } else if (this.roll < obj.roll) {
    //         return -1;
    //     } else {
    //         return 0;
    //     }
    // }
    @Override
    public String toString() {
        return "Student{ " + "Roll: " + roll + ", Name: " + name + ", Marks: " + marks + " }";
    }

}
