// Slides 31-35 - Implementing a Queue with Links (LinkedQueue)
public class LinkedQueue<T> implements QueueADT<T> {
    private Node<T> head;
    private Node<T> tail;
    private int counter;

    public LinkedQueue() {
        head = null;
        tail = null;
        counter = 0;
    }

    // Slide 32 - enqueue, isEmpty
    public void enqueue(T element) {
        Node<T> node = new Node<>(element);
        if (isEmpty())
            head = node;
        else
            tail.setNext(node);
        tail = node;
        counter++;
    }

    public boolean isEmpty() {
        return counter == 0;
    }

    // Slide 33 - dequeue
    public T dequeue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        T result = head.getElement();
        head = head.getNext();
        counter--;
        if (isEmpty())
            tail = null;
        return result;
    }

    // Slide 34 - size, first
    public int size() {
        return counter;
    }

    public T first() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        return head.getElement();
    }

    // Slide 35 - print
    public void printQueue() throws EmptyQueueException {
        if (isEmpty())
            throw new EmptyQueueException();
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.getElement() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}
