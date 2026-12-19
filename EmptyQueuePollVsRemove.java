// Slides 20-21 - Empty Queue: poll() or remove()?
import java.util.LinkedList;
import java.util.Queue;

public class EmptyQueuePollVsRemove {
    public static void main(String[] args) {
        Queue<String> line = new LinkedList<>();   // empty

        System.out.println("poll():   " + line.poll());      // prints null
        System.out.println("remove(): " + line.remove());    // throws NoSuchElementException

        // Safe pattern:
        // if (!line.isEmpty()) { line.remove(); }
    }
}
