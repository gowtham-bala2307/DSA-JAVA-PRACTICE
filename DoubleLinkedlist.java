class Node{
    int data;
    Node next;
    Node prev;
    Node(int data)
    {
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
class DoubleLinkedlist{
    Node head = null;

    void insertbegining(int data){
    Node newnode = new Node(data);
    if(head==null){
        head=newnode;
        return;
    }
    newnode.next=head;
    head.prev = newnode;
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
        newnode.prev=temp;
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
        newnode.prev=temp;
        temp.next=newnode;
        temp.next.prev=newnode;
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
        if(temp.next==null || temp == null){
            return;
    }
        temp.next.prev=temp;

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
        if(temp.next==null || temp == null){
            return;}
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
     

    public static void main(String[] args) {
        DoubleLinkedlist l1= new DoubleLinkedlist();

        l1.insertbegining(10);
        l1.insertbegining(9);
        l1.insertbegining(7);
        l1.insertbegining(6);
        l1.display();
        l1.insertend(11);
        l1.display();
        l1.insertmiddle(2,8);
        l1.display();
        l1.delete(11);
        l1.display();
        l1.deleteindex(4);
        l1.display();

    }
}