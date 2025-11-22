class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class List_Stack {
    Node top = null;

    // insert data
    void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        System.out.println("Element Inserted");
    }

    // remove element
    int pop() {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;  // ✅ semicolon added after println
        }
        int val = top.data;
        top = top.next;
        return val;
    }

    public static void main(String[] args) {
        List_Stack st = new List_Stack();
        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.pop() + " popped from stack");
    }
}
