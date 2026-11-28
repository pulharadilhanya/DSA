package Submission03;

public class CircularDoublyLinkedList {
    // Node class
    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            next = null;
            prev = null;
        }
    }

    Node head = null;
    Node tail = null;


    // 1. INSERT FIRST
    public void insertFirst(int data) {

        Node newNode = new Node(data);

        if (head == null) {

            head = tail = newNode;

            newNode.next = newNode;
            newNode.prev = newNode;

        } else {

            newNode.next = head;
            newNode.prev = tail;

            head.prev = newNode;
            tail.next = newNode;

            head = newNode;
        }
    }


    // 2. INSERT LAST
    public void insertLast(int data) {

        Node newNode = new Node(data);

        if (head == null) {

            head = tail = newNode;

            newNode.next = newNode;
            newNode.prev = newNode;

        } else {

            newNode.prev = tail;
            newNode.next = head;

            tail.next = newNode;
            head.prev = newNode;

            tail = newNode;
        }
    }


    // 3. INSERT AT POSITION

     public void insertAtPosition(int data, int pos) {

        if (pos < 1) {
            System.out.println("Invalid position");
            return;
        }

        if (pos == 1) {
            insertFirst(data);
            return;
        }

        Node current = head;
        int count = 1;

        while (current != null &&
               count < pos - 1 &&
               current.next != head) {

            current = current.next;
            count++;
        }

        if (current == null || count != pos - 1) {
            System.out.println("Invalid position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = current.next;
        newNode.prev = current;

        current.next.prev = newNode;
        current.next = newNode;

        if (current == tail) {
            tail = newNode;
        }
    }


    // 4. INSERT AFTER KEY
    public void insertAfter(int key, int data) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {

            if (current.data == key) {

                Node newNode = new Node(data);

                newNode.next = current.next;
                newNode.prev = current;

                current.next.prev = newNode;
                current.next = newNode;

                if (current == tail) {
                    tail = newNode;
                }

                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Key not found");
    }


    // 5. INSERT BEFORE KEY
    public void insertBefore(int key, int data) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {

            if (current.data == key) {

                if (current == head) {
                    insertFirst(data);
                    return;
                }

                Node newNode = new Node(data);

                newNode.prev = current.prev;
                newNode.next = current;

                current.prev.next = newNode;
                current.prev = newNode;

                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Key not found");
    }


    // 6. DELETE FIRST
    public void deleteFirst() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {

            head = tail = null;

        } else {

            head = head.next;

            head.prev = tail;
            tail.next = head;
        }
    }


    // 7. DELETE LAST
    public void deleteLast() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {

            head = tail = null;

        } else {

            tail = tail.prev;

            tail.next = head;
            head.prev = tail;
        }
    }


    // 8. DELETE AT POSITION
    public void deleteAtPosition(int pos) {

        if (head == null || pos < 1) {
            System.out.println("Invalid position or empty list");
            return;
        }

        if (pos == 1) {
            deleteFirst();
            return;
        }

        Node current = head;
        int count = 1;

        while (count < pos && current.next != head) {

            current = current.next;
            count++;
        }

        if (count != pos) {
            System.out.println("Invalid position");
            return;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;

        if (current == tail) {
            tail = current.prev;
        }
    }


    // 9. DELETE BY VALUE
    public void deleteByValue(int key) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {

            if (current.data == key) {

                if (current == head) {
                    deleteFirst();
                }

                else if (current == tail) {
                    deleteLast();
                }

                else {

                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }

                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Value not found");
    }


    // DISPLAY FORWARD
    public void displayForward() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {

            System.out.print(current.data + " <-> ");

            current = current.next;

        } while (current != head);

        System.out.println("(Back to Head)");
    }


    // DISPLAY BACKWARD
    public void displayBackward() {

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = tail;

        do {

            System.out.print(current.data + " <-> ");

            current = current.prev;

        } while (current != tail);

        System.out.println("(Back to Tail)");
    }


    // MAIN METHOD
    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        // Insert First
        list.insertFirst(20);
        list.insertFirst(10);

        // Insert Last
        list.insertLast(40);

        // Insert At Position
        list.insertAtPosition(30, 3);

        System.out.println("Initial List:");
        list.displayForward();

        // Insert After
        list.insertAfter(20, 25);

        System.out.println("After Insert After:");
        list.displayForward();

        // Insert Before
        list.insertBefore(40, 35);

        System.out.println("After Insert Before:");
        list.displayForward();

        // Delete First
        list.deleteFirst();

        System.out.println("After Delete First:");
        list.displayForward();

        // Delete Last
        list.deleteLast();

        System.out.println("After Delete Last:");
        list.displayForward();

        // Delete At Position
        list.deleteAtPosition(2);

        System.out.println("After Delete At Position:");
        list.displayForward();

        // Delete By Value
        list.deleteByValue(35);

        System.out.println("After Delete By Value:");
        list.displayForward();

        // Display Backward
        System.out.println("Backward Display:");
        list.displayBackward();
    }
}