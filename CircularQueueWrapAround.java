// Slide 49 - Circular array (capacity 10): wrap-around trace
//   After A-H enqueued:        front=0, rear=8, count=8
//   After A-D dequeued:        front=4, rear=8, count=4
//   After I, J, K, L enqueued: front=4, rear=2, count=8   (elements straddle the end of the array)
public class CircularQueueWrapAround {
    public static void main(String[] args) {
        CircularArrayQueue<Character> q = new CircularArrayQueue<>(10);

        for (char c = 'A'; c <= 'H'; c++) {
            q.enqueue(c);
        }
        System.out.print("After A-H enqueued: ");
        q.printQueue();                       // A B C D E F G H

        for (int i = 0; i < 4; i++) {
            q.dequeue();                      // removes A, B, C, D
        }
        System.out.print("After A-D dequeued: ");
        q.printQueue();                       // E F G H

        for (char c = 'I'; c <= 'L'; c++) {
            q.enqueue(c);                     // I, J fill the end, K, L wrap to index 0, 1
        }
        System.out.print("After I, J, K, L enqueued: ");
        q.printQueue();                       // E F G H I J K L
        System.out.println("Size = " + q.size() + ", first = " + q.first());
    }
}
