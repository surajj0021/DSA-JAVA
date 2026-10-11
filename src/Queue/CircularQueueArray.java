
package Queue;

public class CircularQueueArray {

    static class Cqueue {

        private int front;
        private int rear;
        private final int[] arr;
        private final int size;

        Cqueue(int n) {
            // Prevent creating a queue with invalid capacity.
            if (n <= 0) {
                throw new IllegalArgumentException(
                        "Queue size must be positive"
                );
            }

            front = -1; // -1 means the queue is empty.
            rear = -1;
            arr = new int[n];
            size = n;
        }

        // Check whether the queue is empty.
        public boolean isEmpty() {
            return front == -1;
        }

        // Check whether the circular queue is full.
        public boolean isFull() {
            // The next rear position cannot equal front.
            return (rear + 1) % size == front;
        }

        // Add an element at the rear (enqueue).
        public void add(int val) {
            //Stop immediately if the queue is full.
            if (isFull()) {
                System.out.println("Queue is Full");
                return;
            }

            //Initialize front when inserting the first element.
            if (isEmpty()) {
                front = 0;
            }

            // Move rear forward; wrap around when reaching the end.
            rear = (rear + 1) % size;

            // Store the new element at the rear position.
            arr[rear] = val;
        }

        // Remove and return the front element (dequeue).
        public int remove() {
            // Return immediately if the queue is empty.
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int value = arr[front];

            // If this is the last element, reset the queue.
            if (front == rear) {
                front = -1;
                rear = -1;
            } else {
                // Move front forward, wrapping around if necessary.
                front = (front + 1) % size;
            }
            return value;
        }

        // Return the front element without removing it (peek).
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            return arr[front];
        }

        // Display elements in FIFO order.
        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return;
            }

            System.out.print("Queue: ");

            // ADDED: Traverse circularly from front to rear.
            int i = front;

            while (true) {
                System.out.print(arr[i] + " ");

                if (i == rear) {
                    break;
                }

                i = (i + 1) % size;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Cqueue que = new Cqueue(5);

        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);

        que.display();

        System.out.println("Removed: " + que.remove());
        System.out.println("Removed: " + que.remove());

        que.display();

        System.out.println("Front element: " + que.peek());

        // Demonstrate circular behavior: freed positions can be reused.
        que.add(60);
        que.add(70);

        que.display();
    }
}
