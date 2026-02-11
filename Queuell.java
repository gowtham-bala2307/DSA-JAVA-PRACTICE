public class Queuell{
 class Node{
    int data;
    Node next;
    Node(int data)
    {
        this.data = data;
        this.next = null;
    }
 }
     Node front = null;
     Node rear = null;
    void enqueue(int data){
        Node newnode = new Node(data);
        if(front == null)
        {
            front = newnode;
            rear = newnode;
        }
        rear.next = newnode;
        rear = newnode;
    }
    int dequeue()
    {
        if(front==null){
            throw new IndexOutOfBoundsException("Queue is Empty");

        }
        int temp = front.data;
        front=front.next;
        return temp;
    }

 
    public static void main(String[] args) {
        Queuell q = new Queuell();
      q.enqueue(10);
      q.enqueue(0);
      q.enqueue(50);
      // q.enqueue(50);
      System.out.println(q.dequeue());
      System.out.println(q.dequeue());
      System.out.println(q.dequeue());
      System.out.println(q.dequeue());

    }
}