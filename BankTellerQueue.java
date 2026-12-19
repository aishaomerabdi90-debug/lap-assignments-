// Slide 22 - Bank Teller Line: Served in Order (the fair version, using a Queue)
import java.util.LinkedList;
import java.util.Queue;

public class BankTellerQueue {
    public static void main(String[] args) {
        Queue<String> line = new LinkedList<>();
        line.add("Amina");   // arrived first
        line.add("Hodan");
        line.add("Ali");
        line.add("Yusuf");   // arrived last
        System.out.println("Waiting: " + line);

        while (!line.isEmpty()) {
            System.out.println("Serving: " + line.remove());
        }
        // Output:
        // Waiting: [Amina, Hodan, Ali, Yusuf]
        // Serving: Amina
        // Serving: Hodan
        // Serving: Ali
        // Serving: Yusuf
    }
}
