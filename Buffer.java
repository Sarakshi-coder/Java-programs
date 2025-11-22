public class Buffer{
    public static void main(String[] args){
        StringBuffer sb=new StringBuffer("Java");
        System.out.println(sb.append("Programming"));
        System.out.println(sb.insert(4," is "));
        System.out.println(sb.replace(0,4,"Python"));
        System.out.println(sb.charAt(0));
        System.out.println(sb.substring(0,6));
    }
}