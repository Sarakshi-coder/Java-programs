public class Add{
    public static  void print(){
        System.out.println("This is a void function");
    }
    public static int sum(int a,int b){
        return a+b;
    }
    public  static void main(String[] args){
        System.out.println ("Functions");
        print();
        int result=sum(5,6);
        System.out.println("Sum is: " + result);
    }
} 