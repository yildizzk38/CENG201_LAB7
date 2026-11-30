package Exercise2;

public class StudentDoublyList {
    class Node {
        Student data;
        Node next;
        Node prev;
        Node(Student data) {
            this.data = data;
        }
    }
    Node head;
    Node tail;
    // TODO 1: Insert a student at the end.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    // TODO 2: Search for a student using studentId.
    public Student search(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    // TODO 3: Update a student's grade.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student != null) {
            student.grade = newGrade;
            return true;
        }
        return false;
    }
    // TODO 4: Delete a student using studentId.
    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }
                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }
    // TODO 5: Display records from head to tail.
    public void displayForward() {
        Node current = head;
        System.out.println("\nExercise2.Student Records (Forward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
    // TODO 7: Implement Selection Sort (iterative).
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node minNode = current;
            Node runner = current.next;
            while (runner != null) {
                if (runner.data.grade < minNode.data.grade) {
                    minNode = runner;
                }
                runner = runner.next;
            }
            // Swap Exercise2.Student references
            if (minNode != current) {
                Student temp = current.data;
                current.data = minNode.data;
                minNode.data = temp;
            }
            current = current.next;
        }
    }
    // TODO 8: Implement Insertion Sort (iterative).
    public void insertionSort() {
        if (head == null || head.next == null) {
            return;
        }
        Node current = head.next;
        while (current != null) {
            Student key = current.data;
            Node prevNode = current.prev;
            while (prevNode != null && prevNode.data.grade > key.grade) {
                prevNode.next.data = prevNode.data;
                prevNode = prevNode.prev;
            }
            if (prevNode == null) {
                head.data = key;
            } else {
                prevNode.next.data = key;
            }
            current = current.next;
        }
    }
}
