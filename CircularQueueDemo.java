package Queues;

 class CircularQueue {

    int arr[];
    int front,rear,n;
    CircularQueue(int size){
        arr = new int[size];
        n = size;
        front = -1;
        rear = -1;
    }   

    boolean isFull(){
        return (front == 0 && rear == n-1) || (rear + 1) % n == front;
    }
    void enqueue(int x){
        if(isFull()){
            System.out.println("Circular Queue is full");
            return;
        }
        if(front == -1){
            front = 0;
        }
        rear = (rear + 1) % n;
        arr[rear] = x;
    }
    void print(){
        if(front == -1){
            System.out.println("Circular Queue is empty");
            return;
        }
        int i = front;
        while(true){
            System.out.print(arr[i] + " ");
            if(i == rear){
                break;
            }
            i = (i + 1) % n;
        }
        System.out.println();
    }
    
}
public class CircularQueueDemo{
    public static void main(String[] args){
       CircularQueue cq = new CircularQueue(5);
        cq.enqueue(10);
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.print();
    }
}