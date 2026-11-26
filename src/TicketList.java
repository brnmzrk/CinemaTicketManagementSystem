public class TicketList {
    Node head;

    // node structure to keep ticket data and next
    public class Node{
        Ticket ticket;
        Node next;

        public Node(Ticket ticket){
            this.ticket = ticket;
            next = null;
        }
    }
    // add a new ticket
    public void addTicket(Ticket t) {

        Node newNode = new Node(t);
        System.out.println("Added Ticket: " + t);

        if (head == null){  // if head is null, newNode = head
            head = newNode;
            return;
        }
        Node curr = head;

        // go to last of list
        while (curr.next != null){
            curr = curr.next;
        }
        curr.next = newNode;
    }
    // remove a ticket from the list
    public void removeTicket(int id){

        if (head == null){
            System.out.println("The ticket was not found!");
            return;
        }
        if (head.ticket.getTicketID() == id){
            System.out.println("The ticket: " + id + " removed successfully");
            head = head.next;
            return;
        }
        Node currNode = head, prev = null;
        // loop to find the ticket id
        while (currNode != null && currNode.ticket.getTicketID() != id){
            prev = currNode;
            currNode = currNode.next;
        }// if the ticket not found
        if (currNode == null){
            System.out.println("The ticket was not found!");
        }else { // connect prev to next node
            System.out.println("The ticket: " + id + " removed successfully.");
            prev.next = currNode.next;
        }
    }
    // search for a ticket
    public Ticket findTicket(int id){
        Node currNode = head;
        // search until id matches
        while (currNode != null && currNode.ticket.getTicketID() != id){
            currNode = currNode.next;
        }
        if (currNode == null){
            System.out.println("The ticket was not found!");
            return null;
        }
        System.out.println("Ticket found: " + currNode.ticket.toString());
        return currNode.ticket;
    }
    // print all tickets
    public void printList(){
        if (head == null){
            System.out.println("The list is empty!");
            return;
        }
        System.out.println("The List: ");
        Node currNode = head;
        while (currNode != null){
            System.out.println(currNode.ticket);
            currNode = currNode.next;
        }
        System.out.println();
    }
    public void sortTicketsByShowTime(){
        if (head == null || head.next == null){
            return;
        }
        boolean swap;
        do {
            swap = false;
            Node curr = head;
            while (curr.next != null){
                if (curr.ticket.getShowTime().compareTo(curr.next.ticket.getShowTime()) > 0){

                    Ticket temp = curr.ticket;
                    curr.ticket = curr.next.ticket;
                    curr.next.ticket = temp;
                    swap = true;
                }
                curr = curr.next;
            }

        }while (swap);
    }

    // count the tickets in the list
    public int size(){
        int count = 0;
        Node curr = head;
        while (curr != null){
            count++;
            curr = curr.next;
        }
        return count;
    }


    public Ticket[] toArray(){
        Ticket[] arr = new Ticket[size()];
        Node curr = head;
        int i = 0;
        while (curr != null){
            arr[i++] = curr.ticket;
            curr = curr.next;
        }
        return arr;
    }
    public static void main(String[] args){

        TicketList ticket1 = new TicketList();

        // adding 5 tickets
        ticket1.addTicket(new Ticket("Baran Mızrak","Recep İvedik 8","A14","22.00",321221));
        ticket1.addTicket(new Ticket("Berhan Gül","Recep İvedik 7","A15","21.00",321222));
        ticket1.addTicket(new Ticket("Ege Ubay","Recep İvedik 6","A16","20.00",321223));
        ticket1.addTicket(new Ticket("Can Demir","Recep İvedik 5","A17","19.00",321224));
        ticket1.addTicket(new Ticket("Tunahan Akyol","Recep İvedik 4","A18","18.00",321225));
        System.out.println();

        // removing 1 ticket
        ticket1.removeTicket(321222);
        System.out.println();

        // finding the ticket
        ticket1.findTicket(321221);
        System.out.println();

        // print the final list
        ticket1.printList();
    }
}

