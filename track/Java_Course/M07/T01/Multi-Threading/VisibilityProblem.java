
public class VisibilityProblem {

    static boolean flag = false;
    // static volatile boolean flag = false; // volatile keyword will solve the visibility problem

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
            System.out.println("Thread-1 is resumed");
            flag = true; //Thread-2 never gaet this updated value and this situation is called visibility problem
        });

        Thread t2 = new Thread(() -> {
            while (!flag) {

            }
            System.out.println("Thread-2 is finished");
        });

        t1.start();
        t2.start();
    }
}
