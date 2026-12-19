// Slide 13 - Queue Operations (figure):
// Initial queue 28,19,45,13,7 -> x = Q.dequeue() -> Q.enqueue(21) -> Q.enqueue(74)
public class QueueOperationsTrace {
    public static void main(String[] args) {
        LinkedQueue<Integer> q = new LinkedQueue<>();
        q.enqueue(28);
        q.enqueue(19);
        q.enqueue(45);
        q.enqueue(13);
        q.enqueue(7);
        System.out.print("1. Initial queue: ");
        q.printQueue();

        int x = q.dequeue();
        System.out.print("2. x = Q.dequeue() -> x = " + x + ", queue: ");
        q.printQueue();

        q.enqueue(21);
        System.out.print("3. Q.enqueue(21): ");
        q.printQueue();

        q.enqueue(74);
        System.out.print("4. Q.enqueue(74): ");
        q.printQueue();

        System.out.println("Front = " + q.first() + " | Size = " + q.size());
        // Final queue: 19 45 13 7 21 74   (Front = 19, Size = 6)
    }
}
