class Node{
    int data;
    Node next;
    Node(int data){
        this.data = data;
    }
}
class stacklinkedlist{
    Node top = null;
     void push(int data){
        Node newnode = new Node(data);
        if(top==null){
            top=newnode;
            return;
        }
        newnode.next = top;
        top=newnode;
     }
     int pop(){
        int temp = top.data;
        top=top.next;
        return temp;
     }
     int peek()
     {
        return top.data;
     }
     boolean isempty(){
        if(top==null){
            return true;
        }
        return false;
     }




    public static void main(String[] args) {
        stacklinkedlist stack = new  stacklinkedlist();
          stack.push(10);
          stack.push(20);
          stack.push(30);
          stack.push(40);
          
         System.out.println( stack.pop());
          System.out.println(stack.peek());
          System.out.println(stack.isempty());


    }
}