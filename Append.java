import java.util.Scanner;
public class Append{
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Java");
        // sb.append(" Programming");
        // System.out.println(sb);
        System.out.println(sb.append(" Programming"));
        System.out.println(sb.insert(5,"Advance "));
         System.out.println(sb.replace(0,4,"Python"));
          System.out.println(sb.charAt(7));
           System.out.println(sb.reverse());
        

    }
}
