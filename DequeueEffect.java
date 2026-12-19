// Slide 4 - Dequeue Effect: enqueue 10, 20, 30 then dequeue -> which value comes out?
import java.util.LinkedList;
import java.util.Queue;

public class DequeueEffect {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);   // enqueue(10)
        queue.add(20);   // enqueue(20)
        queue.add(30);   // enqueue(30)

        int out = queue.remove();   // dequeue()
        System.out.println("dequeue() -> " + out);   // 10 (FIFO)
        System.out.println("Queue now: " + queue);   // [20, 30]

        // Compare with the stack: push 10, 20, 30 then pop() gives 30
    }
}
