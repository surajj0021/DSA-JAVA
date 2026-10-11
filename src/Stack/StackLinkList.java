
package Stack;

public class StackLinkList {

    static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            next = null;
        }
    }

    static class Stack {

        public static Node head;

        public static boolean isEmpty() {
            return head == null;
        }

        public static void push(int val) {
            Node newNode = new Node(val);

            newNode.next = head;
            head = newNode;
        }

        public static int pop() {
            if (isEmpty()) return -1;

            int val = head.value;
            head = head.next;
            return val;
        }

        public static int peek() {
            if (isEmpty()) return -1;

            return head.value;
        }

        public static void printStack() {
            Node temp = head;

            while (temp != null) {
                System.out.print(temp.value + " ");
                temp = temp.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(1);
        stack.push(2);
        stack.push(3);

        stack.printStack();

        // IMPROVEMENT: Print the returned values to see the results.
        System.out.println(stack.pop());  // Output: 3
        System.out.println(stack.peek()); // Output: 2

        stack.printStack();
    }
}
