package phase3;

public class StackAndQueue {

    // ================= STACK (LIFO) =================
    static class MyStack {
        private int[] arr;
        private int top; // points to the next free slot (or current top)

        public MyStack(int capacity) {
            arr = new int[capacity];
            top = -1; // empty
        }

        public void push(int x) {
            top++;
            arr[top] = x;
        }

        public int pop() {
            if (isEmpty()) throw new RuntimeException("Stack is empty");
            int val = arr[top];
            top--;
            return val;
        }

        public int peek() {
            if (isEmpty()) throw new RuntimeException("Stack is empty");
            return arr[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }
    }

    // ================= QUEUE (FIFO) =================
    static class MyQueue {
        private int[] arr;
        private int front; // index of first element
        private int rear;  // index where next element will go
        private int size;

        public MyQueue(int capacity) {
            arr = new int[capacity];
            front = 0;
            rear = 0;
            size = 0;
        }

        public void enqueue(int x) {
            if (size == arr.length) throw new RuntimeException("Queue is full");
            arr[rear] = x;
            rear = (rear + 1) % arr.length; // circular wrap-around
            size++;
        }

        public int dequeue() {
            if (isEmpty()) throw new RuntimeException("Queue is empty");
            int val = arr[front];
            front = (front + 1) % arr.length; // circular wrap-around
            size--;
            return val;
        }

        public int peek() {
            if (isEmpty()) throw new RuntimeException("Queue is empty");
            return arr[front];
        }

        public boolean isEmpty() {
            return size == 0;
        }
    }

    // ================= TEST =================
    public static void main(String[] args) {
        MyStack stack = new MyStack(5);
        stack.push(10);
        stack.push(20);
        System.out.println(stack.pop());  // 20
        System.out.println(stack.peek()); // 10

        MyQueue queue = new MyQueue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println(queue.dequeue()); // 10
        System.out.println(queue.peek());    // 20
    }
}