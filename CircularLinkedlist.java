class CircularLinkedlist<T>{
    class Node{
        T data;
        Node next=null;
        Node(T data){
            this.data = data;
        }
    }
        Node tail;
        CircularLinkedlist (){
            tail=null;
        }
     void insertbeginning(T data){
        Node newnode = new Node(data);
        if(tail==null){
            tail=newnode;
            tail.next=newnode;
            return;
        }
         newnode.next = tail.next;
         tail.next=newnode;
     }
     void insertend(T data){
        Node newnode = new Node(data);
        if(tail==null)
        {
            tail=newnode;
            tail.next=newnode;
        }
        newnode.next = tail.next;
        tail.next = newnode;
        tail = newnode;
     }
     void deletebeginning(){
        if(tail == null)
        {
            System.out.println("the list is empty");
            return;
        }
        if(tail.next == null){
            tail=null;
        }
        else{
            tail.next = tail.next.next;
        }
     }
     void deleteatend()
     {if(tail == null)
        {
            System.out.println("the list is empty");
            return;
        }
        if(tail.next == null){
            tail=null;
        }
        else{
             Node temp = tail;
            while(temp.next!=tail){
                temp = temp.next;
            }
            temp.next = tail.next;
            tail = temp;
        }

     }
     void display()
     { Node temp = tail;
       do{
         System.out.print(temp.data+"-->");
          temp=temp.next;
       }while(temp!=tail);
      System.out.print("back to head");
      System.out.println();
     }
     
    public static void main(String[] args) {
        CircularLinkedlist<Integer>list= new CircularLinkedlist<>();
        list.insertbeginning(10);
        list.insertbeginning(9);
        list.insertbeginning(8);
        list.insertbeginning(6);
        list.insertend(11);
        list.deletebeginning();
        list.deleteatend();
        list.display();


    }
}