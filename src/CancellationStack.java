public class CancellationStack {
    Node top;

    private class Node{
        CancellationRecord data;
        Node next;

        public Node(CancellationRecord data){
            this.data = data;
            next = null;
        }
    }

    public void push(CancellationRecord data){
        Node curr = new Node(data);
        System.out.println("Cancelled:  " + data);

        if (top == null){
            top = curr;
            return;
        }

        curr.next = top;
        top = curr;
    }
    public CancellationRecord pop() {
        if (top == null) {
            System.out.println("Stack is empty!");
            return null;
        }
        CancellationRecord x = top.data;
        top = top.next;
        return x;
    }
    public CancellationRecord peek(){
        if (top == null) {
            System.out.println("Stack is empty!");
            return null;
        }
        return top.data;
    }
    public void printStack(){
        Node temp = top;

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

    public static void main(String[] args) {
        CancellationStack stack1 = new CancellationStack();

        stack1.push(new CancellationRecord("Baran Mızrak",123111));
        stack1.push(new CancellationRecord("Berhan Gül",123112));
        stack1.push(new CancellationRecord("Can Demir",123113));
        stack1.push(new CancellationRecord("Ege Ubay",123114));
        stack1.push(new CancellationRecord("Tunahan Akyol",123115));
        System.out.println();

        System.out.println("Removed: " + stack1.pop());
        System.out.println("Removed: " + stack1.pop());
        System.out.println();

        System.out.println("Remaing Stack: ");
        stack1.printStack();
    }
}
