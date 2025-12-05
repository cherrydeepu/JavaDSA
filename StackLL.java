class Node {
    int data;
    Node next;
    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class StackMethods {
    private Node top;
    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public void pop(){
        if(top == null){
            System.out.println("No Data");
            return;
        }
        System.out.println(top.data); // FIXED
        top = top.next;
    }

    public void topValue(){
        if(top == null){
            System.out.println("No Data");
        } else {
            System.out.println(top.data);
        }
    }

    public void display(){
        if(top == null){
            System.out.println("Stack is empty");
            return;
        }
        Node temp = top;
        System.out.print("Stack: ");
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

public class StackLL {
    public static void main(String[] args) {
        StackMethods s = new StackMethods(); // FIXED
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();
        s.topValue();
        s.pop();
        s.display();
    }
}
