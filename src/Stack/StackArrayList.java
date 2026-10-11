
package Stack;

import java.util.ArrayList;

public class StackArrayList {

    public static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();

        public static void push(int value) {
            list.add(value);
        }

        public static int pop() {
            if (list.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            int val = list.getLast();
            list.removeLast();
            return val;
        }

        public static int peek() {
            if (list.isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            return list.getLast();
        }

        public static ArrayList<Integer> display() {
            return new ArrayList<>(list);
        }
    }

    public static void main(String[] args) {
        Stack stack = new Stack();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        stack.pop();

        System.out.println(stack.display()); // Output: [1, 2, 3]
    }
}
