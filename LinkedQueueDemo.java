// Slide 37 - LinkedQueue: Main Class
public class LinkedQueueDemo {
    public static void main(String[] args) {
        LinkedQueue<Integer> linkedqueue = new LinkedQueue<>();
        linkedqueue.enqueue(10);
        linkedqueue.enqueue(20);
        linkedqueue.enqueue(30);
        linkedqueue.enqueue(40);
        System.out.println("Original Queue Elements: ");
        linkedqueue.printQueue();
        linkedqueue.dequeue();
        System.out.println("Queue Elements After Dequeue Operation: ");
        linkedqueue.printQueue();
        linkedqueue.enqueue(99);
        System.out.println("Queue Elements After Enqueue Operation: ");
        linkedqueue.printQueue();
        System.out.println("Element at the head: " + linkedqueue.first());
    }
}
