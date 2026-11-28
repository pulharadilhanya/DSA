package Submission03;

public class LinkedListFIFOQueue {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    Node front = null;
    Node rear = null;

    // 1. Enqueue
    public void enqueue(int data) {

        Node newNode = new Node(data);

        if (rear == null) {

            front = rear = newNode;

        } else {

            rear.next = newNode;

            rear = newNode;
        }
    }

    // 2. Dequeue
    public int dequeue() {

        if (front == null) {

            System.out.println("Queue is empty");
            return -1;
        }

        int value = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        return value;
    }

    // 3. Peek
    public int peek() {

        if (front == null) {

            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    // 4. isEmpty
    public boolean isEmpty() {

        return front == null;
    }

    // 5. Display
    public void display() {

        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = front;

        while (current != null) {

            System.out.print(current.data + " -> ");

            current = current.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        LinkedListFIFOQueue queue =
                new LinkedListFIFOQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Queue:");
        queue.display();

        System.out.println("Front: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());

        System.out.println("After Dequeue:");
        queue.display();
    }
}
