public class SeatQueue {
    Node front,rear;
    int count = 0;

    private class Node{
        SeatRequest request;
        Node next;

        public Node(SeatRequest request){
            this.request = request;
            next = null;
        }
    }
    public void enqueue(SeatRequest request){
        Node temp = new Node(request);

        if (front == null){
            front = rear = temp;
            count++;
            return;
        }
        rear.next = temp;
        rear = temp;
        count++;
    }
    public SeatRequest dequeue(){

        if (front == null){
            System.out.println("Queue is empty!");
            return null;
        }
        SeatRequest removedCus = front.request;
        front = front.next;
        if (front == null){
            rear = null;
        }
        count--;
        return removedCus;
    }
    public int size(){
        return count;
    }
    public void printQueue(){
        if (front == null){
            System.out.println("The Queue is empty!");
            return;
        }

        Node temp = front;
        System.out.println("The Queue:");

        while (temp != null){
            System.out.println(temp.request + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        SeatQueue queue = new SeatQueue();

        queue.enqueue(new SeatRequest(123111,"Interstellar"));
        queue.enqueue(new SeatRequest(123112,"Recep İvedik 1"));
        queue.enqueue(new SeatRequest(123113,"Recep İvedik 2"));
        queue.enqueue(new SeatRequest(123114,"Recep İvedik 3"));
        queue.enqueue(new SeatRequest(123115,"Recep İvedik 4"));
        queue.enqueue(new SeatRequest(123116,"Recep İvedik 5"));
        queue.enqueue(new SeatRequest(123117,"Recep İvedik 6"));
        queue.enqueue(new SeatRequest(123118,"Recep İvedik 7"));

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println();

        queue.printQueue();
        System.out.println("Remaining Queue Size: " + queue.size());
    }
}


