package Exercise2;

public class StudentQueue {
    class Node {
        Student data;
        Node next;
        Node(Student data) {
            this.data = data;
        }
    }
    Node front;
    Node rear;
    // TODO 1: Check whether the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }
    // TODO 2: Add a student to the rear of the queue.
    public void enqueue(Student s) {
        Node newNode = new Node(s);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    // TODO 3: Remove and return the student at the front.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }
        Student removedStudent = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return removedStudent;
    }
    public void display() {
        Node current = front;
        System.out.println("\nWaiting Exercise1.Queue:");
        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}

