public class Stackarray {
    int size;
    int stack[];
    int top=-1;
    Stackarray(int size)
    {this.size=size;
      stack=new int[size];
    }
    void push(int data)
    { if(top==size-1)
    {
        System.out.println("stack overflow");
        return;
    }
      stack[++top] = data;
        
    }
    int pop()
    {if(top==-1)
    {
        System.out.println("stack underflow");
    }
     return stack[top--];
    }
    int peek()
    {  
         System.out.println(stack[top]);
        return stack[top];
    }
    boolean isempty()
    {
        if(top==-1)
        {   System.out.println("true");
            return true;
        }
        System.out.println("false");
        return false;
    }
    void display()
    {if(top==-1)
    {
        System.out.println("stack underflow");
        return;
    }
    
     for(int i=0;i<=top;i++){
        System.out.print(stack[i]+" ");
     }
     System.out.println();
    }
    public static void main(String[] args) {
          Stackarray stack = new  Stackarray(50);
          stack.push(10);
          stack.push(20);
          stack.push(30);
          stack.push(40);
          stack.display();
          stack.pop();
          stack.display();
          stack.peek();
          stack.isempty();


    }
}