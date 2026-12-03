
public class AnonymousClass1 {

    public static void main(String[] args) {
        Program p = new Program() { //here it creating object of anonymous class object with Parent reference
            public void display1() {
                System.out.println("abstract method display-1");
            }

            public void display2() {
                System.out.println("abstract method display-2");
            }
        };

        p.display1();
        p.display2();
    }
}

abstract class Program {

    abstract void display1();

    abstract void display2();
}
