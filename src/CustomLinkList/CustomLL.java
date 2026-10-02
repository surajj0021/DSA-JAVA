package CustomLinkList;

public class CustomLL {

    // Points to the first node of the linked list
    private Node head;

    // Points to the last node of the linked list
    private Node tail;

    // Stores the number of nodes in the linked list
    private int size = 0;


    // Node represents one element of the linked list
    private class Node {
        private int value;
        private Node next;

        // Creates a node with only a value
        public Node(int value) {
            this.value = value;
        }

        // Creates a node with a value and reference to the next node
        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }


    // Creates an empty linked list
    public CustomLL() {
        this.size = 0;
    }


    // Returns the node present at the given index
    public Node getNode(int idx) {
        Node node = head;

        for (int i = 1; i <= idx; i++) {
            node = node.next;
        }

        return node;
    }


    // Inserts a new node at the beginning
    public void InsertFirst(int value) {
        Node node = new Node(value);

        if (head == null) {
            // If the list is empty, both head and tail point to the new node
            head = node;
            tail = node;
        } else {
            // New node points to the current head
            node.next = head;
            head = node;
        }

        size++;
    }


    // Inserts a new node at the end
    public void InsertLast(int value) {
        Node node = new Node(value);

        if (head == null) {
            // If the list is empty, new node becomes both head and tail
            head = node;
            tail = node;
        } else {
            // Current tail points to the new node
            tail.next = node;
            tail = node;
        }

        size++;
    }


    // Inserts a new node at the given index
    public void Insert(int value, int idx) {

        if (idx < 0 || idx > size) {
            System.out.println("Invalid index");
            return;
        }

        if (idx == 0) {
            InsertFirst(value);
        } else if (idx == size) {
            InsertLast(value);
        } else {
            Node node = new Node(value);

            // Get the node just before the required position
            Node temp = getNode(idx - 1);

            // Connect the new node between temp and temp.next
            node.next = temp.next;
            temp.next = node;

            size++;
        }
    }


    // Deletes the first node
    public void DeleteFirst() {
        if (head == null) {
            System.out.println("There is no Linked List");
            return;
        }

        head = head.next;
        size--;

        // If the list becomes empty, tail should also be null
        if (size == 0) {
            tail = null;
        }
    }


    // Deletes the last node
    public void DeleteLast() {
        if (head == null) {
            System.out.println("There is no Linked List");
            return;
        }

        // If there is only one node
        if (size == 1) {
            head = null;
            tail = null;
            size--;
            return;
        }

        // Get the node before the last node
        Node temp = getNode(size - 2);

        // Make this node the new tail
        tail = temp;
        tail.next = null;

        size--;
    }


    // Displays all elements of the linked list
    public void Display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }

        System.out.println("NULL");
        System.out.println("size = " + size);
    }


    public static void main(String[] args) {

        CustomLL ll = new CustomLL();

        // Insert elements at the beginning
        ll.InsertFirst(10);
        ll.InsertFirst(20);

        // Insert elements at the end
        ll.InsertLast(30);
        ll.InsertLast(40);

        // Display the current linked list
        ll.Display();

        // Get node at index 2
        Node node = ll.getNode(2);
        System.out.println("Node at index 2: " + node.value);

        // Insert 25 at index 2
        ll.Insert(25, 2);
        ll.Display();

        // Delete the first node
        ll.DeleteFirst();
        ll.Display();

        // Delete the last node
        ll.DeleteLast();
        ll.Display();

        // Insert at first and last again
        ll.InsertFirst(5);
        ll.InsertLast(50);
        ll.Display();
    }
}