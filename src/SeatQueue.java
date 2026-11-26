public class SeatQueue {
    Node front,rear;
    int count = 0;

    // node structure to keep queue data and next
    private class Node{
        SeatRequest request;
        Node next;

        // constructor
        public Node(SeatRequest request){
            this.request = request;
            next = null;
        }
    }
    // add a new queue
    public void enqueue(SeatRequest request){
        Node temp = new Node(request);
        System.out.println("Added Seat Requeset: " + request);

        // if queue is null, then temp will be first queue
        if (front == null){
            front = rear = temp;
            count++;
            return;
        }
        // else add the temp to last of queue
        rear.next = temp;
        rear = temp;
        // increase the count by 1
        count++;
    }
    // delete a new queue
    public SeatRequest dequeue(){

        if (front == null){
            System.out.println("Queue is empty!");
            return null;
        }
        // store data which will delete
        SeatRequest removedCus = front.request;
        front = front.next;
        if (front == null){
            rear = null;
        }
        // decrease the count by 1
        count--;
        return removedCus;
    }
    // return queue size
    public int size(){
        return count;
    }
    // print the queue
    public void printQueue(){
        if (front == null){
            System.out.println("The Queue is empty!");
            return;
        }

        Node temp = front;
        System.out.println("The Queue:");

        // go around the queue
        while (temp != null){
            System.out.println(temp.request + " ");
            temp = temp.next;
        }
    }

    // look at the front
    public SeatRequest peek(){
        if (front == null){
            return null;
        }
        return front.request;
    }


    public SeatRequest[] toArray(){
        SeatRequest[] arr = new SeatRequest[count];
        Node temp = front;
        int i = 0;
        while (temp != null){
            arr[i++] = temp.request;
            temp = temp.next;
        }
        return arr;
    }
}


