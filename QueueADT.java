// Slide 24 - A Queue ADT (classic operations)
public interface QueueADT<T> {
    void enqueue(T element);
    T dequeue();
    T first();
    boolean isEmpty();
    int size();
    String toString();
}
