class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}  
    class DoublelinkedFuntions{
        private Node head=null;
        private Node tail=null;
    public void addlast(int data){
        Node newNode=new Node(data);
        if(tail==null){
            head=tail=newNode;
            return;

        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
    }
    // Insert at front
    public void insertfront(int data) {
        Node newNode = new Node(data);

        newNode.next = head;  // Step 2
        newNode.prev = null;  // Step 3

        if (head != null) {
            head.prev = newNode; // Step 4
        }

        head = newNode; // Step 5
    }
    public void addfirst(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    
    public void forward(){
        Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+"->");
        temp=temp.next;
     }
     System.out.println("null");
     
    }
    public void backward(){
        Node temp=tail;
    while(temp!=null){
        System.out.print(temp.data+"<-");
        temp=temp.prev;
     }
     System.out.print("null");
    }
    public void deletelast(){
        if(tail==null){
            System.out.println("Empty");
            return;
            
        }
        
        tail=tail.prev;
        if(tail!=null){
            tail.next=null;
        }
        else{
            head=null;
        }
        
    }
    public void deletefirst(){
        if(head==null){
            System.out.println("Empty");
            return;
        }
        head=head.next;
        if(head!=null){
            head.next=null;
        }
        else{
            head=null;
        }
    }
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    
} 
    public class DoublyLL {
    public static void main(String[] args) {
        DoublelinkedFuntions f=new DoublelinkedFuntions();
        f.insertfront(10);
        f.insertfront(20);
        f.insertfront(30);
         f.forward();

        f.addfirst(40);
        f.forward();
        f.deletelast();
        f.forward();

        f.deletefirst();
        f.forward();
        //f.backward();
       // f.deletelast();
        


        
    }
    
}