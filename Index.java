class Student {
    String name;
    int RollNumber;
    int age;
    

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    
    }

    Student(String name, int RollNumber, int age) {
        this.name = name;
        this.RollNumber = RollNumber;
        this.age = age;
        
    }

    void show() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        if (this.RollNumber != 0) {
            System.out.println("Roll Number: " + RollNumber);
        }
    }
}

public class Index {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 20);
        Student s2 = new Student("Bob", 101, 24);

        s1.show();
        s2.show();
    }
}
