import java.util.Scanner;
public class Product{
    public static void main(String[] args){
        Scanner sc=new  Scanner(System.in);
        int n=sc.nextInt();
        int  arr[]=new int[n];
        int product=1;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            product=product*arr[i];
        }
        System.out.println(product);
        for(int i=0;i<n;i++){
            if(i==n-1){
                product=product/arr[0];
                System.out.println(product);
                break;
            }
            product/=arr[i+1];
            System.out.println(product);
            product*=arr[i+1];
        }
    }
}