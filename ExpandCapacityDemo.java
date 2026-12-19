// Slides 56-57 - Demo of automatic capacity expansion
public class ExpandCapacityDemo {
    public static void main(String[] args) {
        ExpandableCircularQueue<Integer> q = new ExpandableCircularQueue<>(4);

        for (int i = 1; i <= 4; i++) {
            q.enqueue(i * 10);
        }
        System.out.println("Full queue, capacity = " + q.capacity());
        q.printQueue();                       // 10 20 30 40

        q.dequeue();                          // front moves, so the queue will wrap around
        q.enqueue(50);                        // rear wraps to index 0
        System.out.print("After dequeue + enqueue(50): ");
        q.printQueue();                       // 20 30 40 50

        q.enqueue(60);                        // array is full -> expandCapacity() doubles it
        System.out.println("After enqueue(60), capacity = " + q.capacity());
        q.printQueue();                       // 20 30 40 50 60
        System.out.println("Size = " + q.size() + ", first = " + q.first());
    }
}
