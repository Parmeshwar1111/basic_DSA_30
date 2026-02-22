package linklisttttt;

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}
  
class LinkedList {
    Node head;

    // Insert at end
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Insert at any index (middle)
    public void insertAtIndex(int index, int data) {
        Node newNode = new Node(data);

        // Case 1: Insert at beginning
        if (index == 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        // Traverse to index - 1
        Node temp = head;
        int currentIndex = 0;

        while (temp != null && currentIndex < index - 1) {
            temp = temp.next;
            currentIndex++;
        }

        // If index is out of bounds
        if (temp == null) {
            System.out.println("Index out of range");
            return;
        }

        // Insert in middle
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Display list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Insert some elements
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Original List:");
        list.display();

        // Insert in the middle
        System.out.println("Inserting 99 at index 2...");
        list.insertAtIndex(2, 99);

        System.out.println("Updated List:");
        list.display();

        // Insert at beginning
        System.out.println("Inserting 5 at index 0...");
        list.insertAtIndex(0, 5);

        System.out.println("Updated List:");
        list.display();

        // Insert at end using index
        System.out.println("Inserting 77 at index 10 (out of range test)...");
        list.insertAtIndex(10, 77);
    }
}
