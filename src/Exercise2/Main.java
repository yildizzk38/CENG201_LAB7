package Exercise2;

public class Main {
    public static void main(String[] args) {
        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();
        // TODO 1: Create five Exercise2.Student objects.
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);
        // TODO 2: Insert all students into studentList.
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);
        // TODO 3: Enqueue all students into waitingQueue.
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);
        // TODO 4: Display the initial waiting queue.
        waitingQueue.display();
        // TODO 5: Grade the first three students.
        System.out.println("\n--- Grading Assignments ---");
        int[] newGrades = {80, 95, 65};
        for (int grade : newGrades) {
            Student gradedStudent = waitingQueue.dequeue();
            if (gradedStudent != null) {
                studentList.updateGrade(gradedStudent.studentId, grade);
                System.out.println(gradedStudent.name + " graded: " + grade);
            }
        }
        // TODO 6: Display the remaining waiting queue.
        waitingQueue.display();
        // TODO 7: Search for student ID 24444004.
        System.out.println("\n--- Search Exercise2.Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Exercise2.Student found: " + found);
        } else {
            System.out.println("Exercise2.Student not found.");
        }
        // TODO 8: Delete student ID 24444005.
        System.out.println("\n--- Delete Exercise2.Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Exercise2.Student 24444005 deleted successfully.");
        } else {
            System.out.println("Exercise2.Student not found.");
        }
        // TODO 9: Display all student records.
        studentList.displayForward();
        // TODO 10: Choose one of the sorting algorithms and display the record.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
    }
}
/*
 * =========================================================================
 * PART D - TIME COMPLEXITY TABLE & QUESTIONS (IN ENGLISH)
 * =========================================================================
 *
 * Data Structure Type   | Operation                  | Best Case | Worst Case
 * ----------------------|----------------------------|-----------|-----------
 * Exercise1.Queue                 | Enqueue (with rear)        | O(1)      | O(1)
 * Exercise1.Queue                 | Dequeue                    | O(1)      | O(1)
 * Doubly Linked List    | Insert at end (with tail)  | O(1)      | O(1)
 * Doubly Linked List    | Search by ID               | O(1)      | O(n)
 * Doubly Linked List    | Delete by ID               | O(1)      | O(n)
 * Selection Sort        | Sorting                    | O(n^2)    | O(n^2)
 * Insertion Sort        | Sorting                    | O(n)      | O(n^2)
 *
 * Why do the sorting algorithms have different complexities?
 *
 * Selection Sort:
 * O(n^2) in all cases (because it always scans the entire remaining unsorted
 * portion of the list to find the minimum element, regardless of whether
 * the list is already sorted).
 *
 * Insertion Sort:
 * Best case: O(n) (when the list is already sorted, each element is compared
 * only once with its immediate predecessor and no shifts are needed).
 */
