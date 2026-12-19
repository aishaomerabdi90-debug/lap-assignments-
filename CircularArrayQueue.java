// Slides 51-55 - Circular Array Queue (front/rear wrap-around)
public class CircularArrayQueue<T> implements QueueADT<T> {
    private final static int DEFAULT_CAPACITY = 10;
    private int front, rear, count;
    private T[] queue;

    // Slide 51 - constructors
    @SuppressWarnings("unchecked")
    public CircularArrayQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) (new Object[initialCapacity]);
    }

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    // Slide 52 - enqueue
    public void enqueue(T element) {
        if (size() == queue.length)
            throw new FullQueueException();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    // Slide 53 - dequeue
    public T dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        T result = queue[front];
        queue[front] = null;
        front = (front + 1) % queue.length;
        count--;
        return result;
    }

    public T first() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return queue[front];
    }

    // Slide 54 - size, isEmpty
    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    // Slide 55 - print
    public void printQueue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        int index = front;
        for (int i = 0; i < count; i++) {
            System.out.print(queue[index] + " ");
            index = (index + 1) % queue.length;
        }
        System.out.println();
    }
}
