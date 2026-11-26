public class CancellationStack {
    Node top;

    // Node class
    private class Node{
        CancellationRecord data;
        Node next;

        public Node(CancellationRecord data){
            this.data = data;
            next = null;
        }
    }

    // adding a data to stack
    public void push(CancellationRecord data){
        Node curr = new Node(data);
        System.out.println("Cancelled:  " + data);

        // if stack is empty then new data = top
        if (top == null){
            top = curr;
            return;
        }
        // if stack is not empty linking to top
        curr.next = top;
        top = curr;
    }
    // deleteing the top from stack
    public CancellationRecord pop() {
        // if stack is empty
        if (top == null) {
            System.out.println("Stack is empty!");
            return null;
        }
        // store the deleted data
        CancellationRecord x = top.data;
        top = top.next;
        return x;
    }
    // looking the data without pop
    public CancellationRecord peek(){
        if (top == null) {
            System.out.println("Stack is empty!");
            return null;
        }
        return top.data;
    }
    // print all stack
    public void printStack(){
        Node temp = top;

        //if stack is empty
        if (temp == null){
            System.out.println("Stack is empty!");
            return;
        }

        System.out.println("Cancellation: ");
        while (temp != null){
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    // count the records in the stack
    public int size(){
        int count = 0;
        Node temp = top;
        while (temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public CancellationRecord[] toArray(){
        CancellationRecord[] arr = new CancellationRecord[size()];
        Node temp = top;
        int i = 0;
        while (temp != null){
            arr[i++] = temp.data;
            temp = temp.next;
        }
        return arr;
    }
    public static void main(String[] args) {
        CancellationStack stack1 = new CancellationStack();

        // add 5 stack
        stack1.push(new CancellationRecord("Baran Mızrak",123111));
        stack1.push(new CancellationRecord("Berhan Gül",123112));
        stack1.push(new CancellationRecord("Can Demir",123113));
        stack1.push(new CancellationRecord("Ege Ubay",123114));
        stack1.push(new CancellationRecord("Tunahan Akyol",123115));
        System.out.println();

        // remove 2 from stack
        System.out.println("Removed: " + stack1.pop());
        System.out.println("Removed: " + stack1.pop());
        System.out.println();

        System.out.println("Remaing Stack: ");
        stack1.printStack();
    }
}
