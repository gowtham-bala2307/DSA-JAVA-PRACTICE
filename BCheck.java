
public class BCheck {

  int size;
  char[] stack;
  int top = -1;

  BCheck() {
      size = 100;
      stack = new char[size];
  }
  
  void push(char data) {
      if(top == size - 1) {
          System.out.println("Overflow");
          return;
      }
      stack[++top] = data;
  }

  char pop() {
      if(top == -1) {
          System.out.println("Underflow");
          return '\0';
      }
      return stack[top--];
  }

  char peek() {
      if(top == -1) {
          System.out.println("Stack is empty");
          return '\0';
      }
      return stack[top];
  }

  boolean isEmpty() {
      return top == -1;
  }

  boolean isValid(String exp) {
      BCheck stack = new BCheck();
      for(char c: exp.toCharArray()) {
          if(c == '{' || c == '(' || c == '[') {
              stack.push(c);
          }
          else if(c == '}' || c == ')' || c == ']') {
              if(stack.isEmpty()) {
                  return false;
              }
              char current = stack.pop();
              if((current == '{' && c != '}') ||
                 (current == '[' && c != ']') ||
                 (current == '(' && c != ')')) {
                  return false;
              }
          }
      }
      return stack.isEmpty();
  }

  public static void main(String[] args) {
      BCheck st = new BCheck();
      System.out.println(st.isValid("((a+b)"));
  }
}
