
package Queue;

public class QueueArray {

    public static class QueueArr {

        private int rear = -1;
        private final int size;
        private final int[] arr;

        QueueArr(int n) {
            //Validate the queue capacity.
            if (n <= 0) {
                throw new IllegalArgumentException(
                        "Queue size must be positive"
                );
            }

            size = n;
            arr = new int[n];
        }

        // Is Empty
        public boolean isEmpty() {
            return rear == -1;
        }

        // Is Full
        public boolean isFull() {
            return rear == size - 1;
        }

        // Enqueue: Add an element to the rear.
        public void add(int val) {
            if (isFull()) {
                System.out.println("Queue Is Full");
                return;
            }

            rear++;
            arr[rear] = val;
        }

        // Dequeue: Remove the front element.
        public int remove() {
            if (isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }

            int val = arr[0];

            // Shift remaining elements to the left.
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }

            rear--; //Update the last occupied index.
            return val;
        }

        // Peek: Return the front element without removing it.
        public int peek() {
            if (isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }

            return arr[0];
        }

        // Display all elements currently in the queue.
        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }

            // CHANGED: Display only elements currently in the queue.
            for (int i = 0; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        QueueArr queue = new QueueArr(10);

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);

        System.out.println("Removed: " + queue.remove());
        System.out.print("Queue: ");
        queue.display();
        System.out.println("Front: " + queue.peek());
    }
}
