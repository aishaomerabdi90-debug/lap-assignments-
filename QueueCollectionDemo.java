// Slides 18-19 - Queue Collection Example (java.util.Queue + LinkedList)
import java.util.LinkedList;
import java.util.Queue;

public class QueueCollectionDemo {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        System.out.println("Front Element: " + queue.peek());
        int r = queue.remove();
        System.out.println("Removed item: " + r);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("Queue Status: " + queue.isEmpty());
        queue.offer(100);
        System.out.println("Queue Elements: " + queue);
        queue.poll();
        System.out.println("Queue Elements after removal: " + queue);

        // Output:
        // Front Element: 10
        // Removed item: 10
        // Queue Size: 3
        // Queue Status: false
        // Queue Elements: [20, 30, 40, 100]
        // Queue Elements after removal: [30, 40, 100]
    }
}
