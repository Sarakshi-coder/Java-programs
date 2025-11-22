public class Basic{
    public  static void main(String[] args){
        String str="Java Programming..!";
        System.out.println(str);
        System.out.println(str.length());
        char ch=str.charAt(4);
        System.out.println(ch);


        String subStr=str.substring(0,6);
        System.out.println(subStr);
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());


        String company="Amazon,Google,Microsoft,Apple";
        String res[]=company.split(",");
        for(String s:res){
            System.out.print(s + " ");
        }
    }
}