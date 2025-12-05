class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class ListOfFunctions {
    static Node head;

    // Add at beginning
    public static void addfirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println(data + " is added");
    }

    // Insert at end
    public static void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            System.out.println(data + " is added");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        System.out.println(data + " is added");
    }
    // Insert at index
    public static void indexInsert(int data, int index) {
        Node newNode = new Node(data);

        if (index == 0) {
            addfirst(data);
            return;
        }

        Node temp = head;

        for (int i = 0; temp != null && i < index - 1; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Index out of bounds");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        System.out.println(data + " is added");
    }

    // Count nodes
    public static int count() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    // Display list
    public static void display() {
        System.out.print("Linked List: ");
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Search a value
    public static boolean search(int key) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println(key + " is found");
                return true;
            }
            temp = temp.next;
        }

        System.out.println(key + " is not found");
        return false;
    }

    // Delete node by index
    public static void deleteIndex(int index) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (index == 0) {
            System.out.println(head.data + " is deleted");
            head = head.next;
            return;
        }

        Node temp = head;

        for (int i = 0; temp != null && i < index - 1; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Index out of range");
            return;
        }

        System.out.println(temp.next.data + " is deleted");
        temp.next = temp.next.next;
    }

    // Delete node by value
    public static void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.data == value) {
            System.out.println(value + " is deleted");
            head = head.next;
            return;
        }

        Node temp = head;
        while (temp.next != null && temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found!");
            return;
        }

        System.out.println(value + " is deleted");
        temp.next = temp.next.next;
    }

    // Reverse list
    public static void reverseList() {
        Node prev = null;
        Node current = head;
        Node next;

        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
        System.out.println("List reversed");
    }
}

public class SinglyLLModify {
    public static void main(String[] args) {

        ListOfFunctions ll = new ListOfFunctions();

        ll.addfirst(10);
        ll.addfirst(20);
        ll.addfirst(30);
        ll.addfirst(40);

        ll.display();
        System.out.println("Total nodes: " + ll.count());

        ll.search(30);
        ll.search(99);

        ll.insert(50);
        ll.indexInsert(25, 2);

        ll.display();

        ll.deleteIndex(3);
        ll.deleteByValue(20);

        ll.display();

        ll.reverseList();
        ll.display();
    }
}
