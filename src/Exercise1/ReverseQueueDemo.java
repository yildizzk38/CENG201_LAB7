package Exercise1;

public class ReverseQueueDemo {

    // Step 5: Implement the recursive method.

    public static void reverseQueue(Queue queue1, Queue queue2) {

        // Base case:

        // If queue1 is empty, stop recursion.

        if (queue1.isEmpty()) {

            return;

        }

        // Remove the front element from queue1.

        int value = queue1.dequeue();

        // Recursive call:

        // Process the remaining elements.

        reverseQueue(queue1, queue2);

        // After recursion returns,

        // insert the removed element into queue2.

        queue2.enqueue(value);

    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();

        Queue queue2 = new Queue();

        // Step 6: Insert values into queue1.

        queue1.enqueue(10);

        queue1.enqueue(20);

        queue1.enqueue(30);

        queue1.enqueue(40);

        queue1.enqueue(50);

        System.out.println("Original Exercise1.Queue:");

        queue1.display();

        // Step 7: Call the recursive method.

        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Exercise1.Queue:");

        queue2.display();

    }

}

/*

 * ==========================================

 * EXERCISE 1 QUESTIONS & ANSWERS

 * ==========================================

 *

 * 1. What would happen if we placed queue2.enqueue(value) before the recursive call?

 * Answer: If queue2.enqueue(value) was placed before the recursive call, the elements

 * would be enqueued into queue2 in their original order (FIFO), resulting in a copy

 * of the original queue (10 -> 20 -> 30 -> 40 -> 50) rather than a reversed queue.

 *

 * 2. What is the time complexity?

 * Answer: The time complexity is O(n), where n is the number of elements in the queue.

 * This is because every element is processed (dequeued and enqueued) exactly once.

 */




