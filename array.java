 class array {
        int [] arr;
        int size;
        int capacity;
        
        array(int capacity)
        {
        	arr=new int[capacity];
        	this.capacity=capacity;
        	size=0;
        }
       boolean insert (int index, int value)
       { if(index<0 || size>=capacity|| index>size)
       {
    	   System.out.println("invalid index");
    	   return false;
       }
    	   for(int i=size;i>index;i--)
    	   {
    		   arr[i]=arr[i-1];   
    	   }
    	   arr[index]=value;
    	   size++;
    	 return true;
       }
       int get(int index)
       {if(index<0||index>=size)
       {
        System.out.println("invalid index");
        return -1;
       }
       System.out.println(arr[index]);
        return arr[index];
       }
       void set(int index, int value)
       { if(index<0||index>=size)
       {
        System.out.println("invalid index");
       }
       arr[index]=value;
       }
       int search(int element)
       {
        for(int i=0;i<size;i++)
        {
            if(arr[i]== element)
            {
                System.out.println("search element index:"+i);
                return -1;
            }
        } return -1;
       }
       void add(int value)
       {if(size>=capacity)
       {
        System.out.println("the array is at full capacity can' add element");
        return;
       }
       arr[size]=value;
       size++;

       }
       void delete(int index)
       {
        if(index>0||index>=size)
        {
            System.out.println("invalid index");
        }
        for(int i=index;i<size-1;i++)
        {
            arr[i]=arr[i+1];
            size--;
        }
       }
       void display()
       {
    	   for(int i=0;i<size;i++)
    	   System.out.print(arr[i]+" ");
           System.out.println();
       }
public static void main(String[] args) {
		array arr1= new array(10);
		arr1.insert(0, 5);
		arr1.insert(1, 4);
        arr1.display();
        arr1.get(0);
        arr1.add(6);
        arr1.add(10);
        arr1.add(48);
        arr1.add(15);
        arr1.display();
        arr1.search(5);
		arr1.display();
        arr1.insert(2,25);
        arr1.display();
        arr1.delete(5);
        arr1.display();

	}
 }