 class Car{
    String brand_Name="Toyota";
    String model="Fortuner";
    int price=5000000;
    void show_data(){
        System.out.println("Brand Name: "+brand_Name);
        System.out.println("Model: "+model);
        System.out.println("Price: "+price);
    }
 }
    // public static void main(String[] args){
    //     Car c1=new Car();
    //     c1.show_data();
    // }
    class Main{
        public static void main(String[] args){
            Car c1=new Car();
            c1.show_data();
        }
    }
