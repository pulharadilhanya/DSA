
package Submission03;
public class LinkedListStack {

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    Node top = null;

    // 1. Push
    public void push(int data) {

        Node newNode = new Node(data);

        newNode.next = top;
        top = newNode;
    }

    // 2. Pop
    public int pop() {

        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }

        int value = top.data;

        top = top.next;

        return value;
    }

    // 3. Peek
    public int peek() {

        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    // 4. isEmpty
    public boolean isEmpty() {

        return top == null;
    }

    // 5. Display
    public void display() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;

        while (current != null) {

            System.out.println(current.data);

            current = current.next;
        }
    }

    // Main method
    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack elements:");
        stack.display();

        System.out.println("Top: " + stack.peek());

        System.out.println("Removed: " + stack.pop());

        System.out.println("After Pop:");
        stack.display();
    }
}
