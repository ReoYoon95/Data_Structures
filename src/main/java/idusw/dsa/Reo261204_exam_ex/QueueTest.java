package idusw.dsa.Reo261204_exam_ex;

public class QueueTest {
    public static void main(String[] args) {
        LinkedQueue<String> queue = new LinkedQueue<>();
        queue.enqueue("a");
        queue.enqueue("b");
        queue.enqueue("c");
        queue.enqueue("d");
        System.out.println(queue.front());
        queue.dequeue();
        System.out.println(queue.front());
    }
}
