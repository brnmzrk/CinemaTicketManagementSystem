public class CancellationStackDemo {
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
