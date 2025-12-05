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

    // Insert node at a given index
    public static void indexInsert(int data, int index) {
        System.out.println("Inserting " + data + " at index " + index);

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
            System.out.println("Index out of bounds.");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        System.out.println("Inserted " + data + " at index " + index);
    }

    // Count the number of nodes
    public static int count() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        System.out.println("Counting nodes... Total = " + count);
        return count;
    }

    // Display the linked list
    public static void display() {
        System.out.print("Linked List: ");
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Add node at beginning
    public static void addfirst(int data) {
        System.out.println("Adding " + data + " at the beginning");
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Insert node at the end
    public static void insert(int data) {
        System.out.println("Inserting " + data + " at the end");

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
        System.out.println("Inserted " + data + " at the end");
    }

    // Reverse the linked list
    public static void reverseList() {
        System.out.println("Reversing the linked list...");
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

        System.out.println("Linked list reversed successfully!");
    }

    // Search for node
    public static boolean search(int key) {
        System.out.println("Searching for " + key + "...");

        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                System.out.println(key + " found in the list.");
                return true;
            }
            temp = temp.next;
        }

        System.out.println(key + " not found in the list.");
        return false;
    }
    //write a function delete a data by using specfic postion
    public static void deleteIndex(int index){
        if(head == null){
            System.out.println("no data");
            return;
        }
        if(index==0){
            head = head.next;
            return;
        }
        Node temp = head;
        for(int i=0;temp!=null && i<index-1;i++){
            temp = temp.next;
        }
        if(temp == null || temp==temp.next){
            System.out.println("out of the range");
            return;
        }
    }
    public static void deleteByValue(int value){
        if(head == null){
            System.out.println("no data");
        }
        if(head.data == value){
            head = head.next;
            return;
        }
        Node temp = head;
        while(temp==null && temp.next.data!=value){
            temp=temp.next;
        }
        if(temp.next == null){
            System.out.println("Not found!");
            return;
        }
    }
}

public class SinglyLL{
    public static void main(String[] args) {

        ListOfFunctions ll = new ListOfFunctions();

        ll.addfirst(10);
        ll.addfirst(20);
        ll.addfirst(30);
        ll.addfirst(40);

        System.out.println();
        ll.display();

        System.out.println();
        System.out.println("Total Nodes: " + ll.count());

        System.out.println();
        ll.search(30);
        ll.search(100);

        System.out.println();
        ll.reverseList();
        ll.display();
    }
}