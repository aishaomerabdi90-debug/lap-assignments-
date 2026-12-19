// Slides 56-57 - Circular Queue with Automatic Capacity Expansion (expandCapacity)
public class ExpandableCircularQueue<T> implements QueueADT<T> {
    private final static int DEFAULT_CAPACITY = 10;
    private int front, rear, count;
    private T[] queue;

    @SuppressWarnings("unchecked")
    public ExpandableCircularQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) (new Object[initialCapacity]);
    }

    public ExpandableCircularQueue() {
        this(DEFAULT_CAPACITY);
    }

    // When the array is full it is doubled instead of throwing FullQueueException
    public void enqueue(T element) {
        if (size() == queue.length)
            expandCapacity();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    // Slide 57 - expandCapacity
    @SuppressWarnings("unchecked")
    private void expandCapacity() {
        T[] larger = (T[]) (new Object[queue.length * 2]);
        for (int scan = 0; scan < count; scan++) {
            larger[scan] = queue[front];
            front = (front + 1) % queue.length;
        }
        front = 0;
        rear = count;
        queue = larger;
    }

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

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int capacity() {
        return queue.length;
    }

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
