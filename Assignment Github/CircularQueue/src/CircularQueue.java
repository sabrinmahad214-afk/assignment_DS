import java.util.Scanner;

public class CircularQueue {

    int[] queue;
    int front, rear, size, capacity;

    // Constructor
    CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }

    // Check if queue is empty
    boolean isEmpty() {
        return size == 0;
    }

    // Check if queue is full
    boolean isFull() {
        return size == capacity;
    }

    // Search for duplicate values
    boolean search(int value) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;

            if (queue[index] == value) {
                return true;
            }
        }
        return false;
    }

    // Insert element (Enqueue)
    void enqueue(int value) {

        if (isFull()) {
            System.out.println("Queue is full!");
            return;
        }

        if (search(value)) {
            System.out.println("Duplicate values are not allowed!");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;

        System.out.println(value + " inserted successfully.");
    }

    // Remove element (Dequeue)
    void dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Deleted element: " + queue[front]);

        front = (front + 1) % capacity;
        size--;
    }

    // Display all elements
    void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.print("Queue elements: ");

        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            System.out.print(queue[index] + " ");
        }

        System.out.println();
    }

    // Main method
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter queue capacity: ");
        int capacity = input.nextInt();

        CircularQueue q = new CircularQueue(capacity);

        int choice;

        do {
            System.out.println("\n===== CIRCULAR QUEUE MENU =====");
            System.out.println("1. Insert (Enqueue)");
            System.out.println("2. Delete (Dequeue)");
            System.out.println("3. Display");
            System.out.println("4. Search");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    int value = input.nextInt();
                    q.enqueue(value);
                    break;

                case 2:
                    q.dequeue();
                    break;

                case 3:
                    q.display();
                    break;

                case 4:
                    System.out.print("Enter value to search: ");
                    int key = input.nextInt();

                    if (q.search(key)) {
                        System.out.println("Element found!");
                    } else {
                        System.out.println("Element not found!");
                    }
                    break;

                case 5:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        input.close();
    }
}