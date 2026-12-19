// Slide 2 - The Unfair Bank (using a Stack: last in, first out)
import java.util.Stack;

public class UnfairBankStack {
    public static void main(String[] args) {
        Stack<String> line = new Stack<>();
        line.push("Amina");   // arrived first
        line.push("Hodan");
        line.push("Ali");
        line.push("Yusuf");   // arrived last

        while (!line.isEmpty()) {
            System.out.println("Serving: " + line.pop());
        }
        // Output:
        // Serving: Yusuf
        // Serving: Ali
        // Serving: Hodan
        // Serving: Amina
    }
}
