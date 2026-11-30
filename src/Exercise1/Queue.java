package Exercise1;

public class Queue {
    private Node front;
    private Node rear;
    public Queue() {
        front = null;
        rear = null;
    }
    // Step 1: Implement enqueue().
    // Add a new node at the rear of the queue.
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    // Step 2: Implement dequeue().
    // Remove and return the front element.
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Exercise1.Queue is empty");
        }
        int data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return data;
    }
    // Step 3: Implement isEmpty().
    public boolean isEmpty() {
        return front == null;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}