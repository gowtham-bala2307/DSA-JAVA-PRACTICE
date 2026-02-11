class Node{
    int data;
    Node next;
    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
class Linkedlist{
    Node head = null;

    void insertbegining(int data){
    Node newnode = new Node(data);
    newnode.next=head;
    head = newnode;
}
    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
        System.out.print("null");
        System.out.println();
    }
    void insertend(int data){
        Node temp=head;
        if(temp == null){
            insertbegining(data);
        }
        Node newnode = new Node(data);
        while(temp.next!=null){
            temp = temp.next;
        }
        temp.next=newnode;
    }
    void insertmiddle(int index,int data)
    {
        if(index<0){
            System.out.println("invalid index");
        }
        Node temp = head;
        for(int i =0;i<index-1;i++)
        {
            temp=temp.next;
        }
        Node newnode = new Node(data);
        newnode.next=temp.next;
        temp.next=newnode;
    }
    void delete(int data){
        Node temp=head;
        if(head.data==data){
            head=head.next;
            return;
        }
        while(temp.next!=null && temp.next.data!=data){
            temp=temp.next;
        }
        if(temp.next==null){
            System.out.println("element is not found in the list");
            return;
        }
        temp.next=temp.next.next;

    }
    void deleteindex(int index){
        Node temp= head;
        if(index<0){
            System.out.println("invalid index");
            return;
        }
        if(index==0)
        {
            head=head.next;
        }
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    void search(int data)
    {
       Node temp=head;
        while(temp!=null){
            if(temp.data==data){
            System.out.print("true");
            }
            temp=temp.next;
        }
        System.out.print("false"); 
        System.out.println();
    }
     void reverse(){
        Node previous = null;
        Node current = head;
        Node next = null;
        while(current!=null){
            next = current.next;
            current.next=previous;
            previous = current;
            current=next;
        } head= previous;
     }

    public static void main(String[] args) {
        Linkedlist l1= new Linkedlist();

        l1.insertbegining(9);
        l1.insertbegining(8);
        l1.insertbegining(7);
        l1.insertbegining(6);
        l1.insertbegining(5);
        l1.insertbegining(4);
        l1.display();
        l1.insertend(10);
        l1.display();
        l1.insertmiddle(3,18);
        l1.display();
        l1.delete(7);
        l1.display();
        l1.delete(4);
        l1.display();
        l1.deleteindex(3);
        l1.display();
        l1.search(4);
        l1.reverse();
        l1.display();
        l1.delete(5);
        l1.display();
    }
}
