// Used by CircularArrayQueue.enqueue() (slide 52) when the array is full
public class FullQueueException extends RuntimeException {
    public FullQueueException() {
        super("Queue is full");
    }
}
