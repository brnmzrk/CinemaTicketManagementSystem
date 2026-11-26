public class SeatQueueDemo {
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
        System.out.println();

        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Removed: " + queue.dequeue());
        System.out.println();

        queue.printQueue();
        System.out.println();

        System.out.println("Remaining Queue Size: " + queue.size());
    }
}
