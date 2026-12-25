package phase3;

public class SinglyLinkedList {
    // Node class
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public SinglyLinkedList() {
        head = null;
        size = 0;
    }

    // 1. Insert at the front
    public void addFirst(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
        size++;
    }

    // 2. Insert at the end
    public void addLast(int val) {
        Node newNode = new Node(val);
        if (head == null) {
            head = newNode;
            size++;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        size++;
    }

    // 3. Remove first matching node
    public void delete(int val) {
        if (head == null) return; // empty list

        // Case 1: target is the head
        if (head.val == val) {
            head = head.next;
            size--;
            return;
        }

        // Case 2: target is somewhere after head
        Node current = head;
        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next; // bypass the matching node
                size--;
                return;
            }
            current = current.next;
        }
    }

    public void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.addFirst(5);
        list.print();

        list.delete(20);
        list.print();

        list.delete(5);
        list.print();

        list.delete(99);
        list.print();
    }
}
