// Slide 23 - Course Waitlist (Try it)
import java.util.LinkedList;
import java.util.Queue;

public class CourseWaitlist {
    public static void main(String[] args) {
        Queue<String> waitlist = new LinkedList<>();
        waitlist.add("Amina");
        waitlist.add("Hodan");
        waitlist.add("Ali");

        // A seat frees up
        String student = waitlist.remove();
        System.out.println(student + " registered");
        System.out.println("Next in line: " + waitlist.peek());
        System.out.println("Still waiting: " + waitlist);

        // 2. Extend it: a second seat frees up
        String second = waitlist.remove();
        System.out.println(second + " registered");
        System.out.println("Still waiting: " + waitlist);

        // Output:
        // Amina registered
        // Next in line: Hodan
        // Still waiting: [Hodan, Ali]
        // Hodan registered
        // Still waiting: [Ali]
    }
}
