import java.util.Stack;

public class QueueUsingStacks<T> {
    private final Stack<T> inStack = new Stack<>();
    private final Stack<T> outStack = new Stack<>();

    public void enqueue(T item) {
        inStack.push(item);
    }

    private void transfer() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) outStack.push(inStack.pop());
        }
    }

    public T dequeue() {
        transfer();
        if (outStack.isEmpty()) throw new RuntimeException("Queue underflow: queue is empty");
        return outStack.pop();
    }

    public T peek() {
        transfer();
        if (outStack.isEmpty()) throw new RuntimeException("Queue is empty");
        return outStack.peek();
    }

    public boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    public static void main(String[] args) {
        QueueUsingStacks<Integer> q = new QueueUsingStacks<>();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        System.out.println(q.dequeue()); // 1
        q.enqueue(4);
        System.out.println(q.peek());    // 2
        System.out.println(q.dequeue()); // 2
        System.out.println(q.dequeue()); // 3
        System.out.println(q.dequeue()); // 4
        System.out.println(q.isEmpty()); // true
    }
}