class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class CircularMethods{
    private Node head = null;

    public void insertFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            newNode.next = head;
            return;
        }
        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        newNode.next = head;
        temp.next = newNode;
        head = newNode;
    }

    public void insertEnd(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            newNode.next = head;
            return;
        }
        Node temp = head;
        while(temp.next != head){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
    }

    public void insertbyPosition(int data, int pos){
        Node newNode = new Node(data);
        if(pos == 1){
            insertFirst(data);
            return;
        }
        Node temp = head;
        int count = 1;
        while(count < pos - 1 && temp.next != head){
            temp = temp.next;
            count++;
        }
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void display(){
        if(head == null){
            System.out.println("No DATA");
            return;
        }
        Node temp = head;
        do{
            System.out.print(temp.data + "->");
            temp = temp.next;
        }while(temp != head);
        System.out.println("(head)");
    }
}

public class CircularLL {
    public static void main(String args[]){
        CircularMethods cll = new CircularMethods();
        
        cll.insertEnd(10);
        cll.insertEnd(20);
        cll.insertEnd(30);
        cll.insertEnd(40);

        cll.insertFirst(10);
        cll.insertFirst(20);
        cll.insertFirst(30);
        cll.insertFirst(40);

        System.out.println("Circular LinkedList:");
        cll.display();

        cll.insertbyPosition(9, 5); // example insertion at position 5
        System.out.println("After inserting 9 at position 5:");
        cll.display();
    }
}
