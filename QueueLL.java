class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class QueueMethods{
    private Node front;
    private Node rear;
    //adding elements into Queue
    public void Enqueue(int data){
        Node newNode=new Node(data);
        if(rear==null){
            front=rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }
    //delete element and return value
    //delete element and return value
    public int Dequeue(){
        if(front==null){
            System.out.print("Queue is empty");
            return -1;
         }

        int value = front.data;   // added line
        front = front.next;

        if(front==null){
            rear=null;
        }
        return value;   // added line
    }

    public void display(){
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    //finding first value
    public int firstvalue(){
        if(front==null){
            System.out.println("Queue is empty");
            return -1;
        }
        return front.data;
    }
}
public class QueueLL {
    public static void main(String args[]){
        QueueMethods qm=new QueueMethods();
        qm.Enqueue(10);
        qm.Enqueue(20);
        qm.Enqueue(30);
        System.out.print("Queue elements: ");
        qm.display();
        System.out.println("Dequeued: " + qm.Dequeue());
        System.out.print("Queue after dequeue: ");
        qm.display();
        System.out.println("First value now: " + qm.firstvalue());

    }
}
