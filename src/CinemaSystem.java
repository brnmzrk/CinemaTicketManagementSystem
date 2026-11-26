public class CinemaSystem {
    // declare the objects from classes
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

    // values used when a waiting customer gets a ticket

    private static final String DEFAULT_SHOW_TIME = "20.00";
    private static final int ROWS = 8;   // A - H
    private static final int COLS = 10;  // 1 - 10
    private int nextTicketId = 500000;   // new ticket id start from here

    public CinemaSystem() {
        ticketList = new TicketList();
        seatQueue = new SeatQueue();
        cancellationStack = new CancellationStack();
    }
    // add ticket
    public void addTicket(Ticket ticket){
        ticketList.addTicket(ticket);
    }
    // add seat request
    public void addSeatRequest(SeatRequest req){
        seatQueue.enqueue(req);
    }
    // add cancellation record
    public void addCancellationRecord(CancellationRecord record){
        cancellationStack.push(record);
    }
    // adding those that fall out of queue to the list
    public void processWaitingCustomer(){
        SeatRequest req = seatQueue.dequeue();

        if (req == null){
            System.out.println("There is no one in the queue!");
            return;
        }

        // find an empty seat for this movie and session
        String seat = findFreeSeat(req.getMovieName(), DEFAULT_SHOW_TIME);
        if (seat == null){
            System.out.println("No empty seat for " + req.getMovieName() + " at " + DEFAULT_SHOW_TIME + "!");
            seatQueue.enqueue(req); // customer wait again
            return;
        }
        // give a unique ticket id
        Ticket newTicket = new Ticket("Customer" + req.getCustomerID(), req.getMovieName(), seat, DEFAULT_SHOW_TIME, generateTicketId());
        System.out.println("Processed Customer " + req.getCustomerID() + " -> Seat " + seat);

        ticketList.addTicket(newTicket);
    }
    // print all
    public void printSystem(){
        System.out.println("-----------ACTIVE TICKETS------------");
        ticketList.printList();

        System.out.println("-----------WAITING QUEUE------------");
        seatQueue.printQueue();
        System.out.println("Queue Size: " + seatQueue.size());
        System.out.println();

        System.out.println("-----------CANCELLATION HISTORY------------");
        cancellationStack.printStack();
        System.out.println();
    }
    // print only the tickets
    public void printTickets(){
        ticketList.printList();
    }
    // sorting by show time
    public void sortTicketsByShowTime(){
        ticketList.sortTicketsByShowTime();
    }

    // create a ticket id that is not used in the list
    private int generateTicketId(){
        while (ticketIdExists(nextTicketId)){
            nextTicketId++;
        }
        return nextTicketId++;
    }
    // check if the ticket id is already in the list
    private boolean ticketIdExists(int id){
        TicketList.Node curr = ticketList.head;
        while (curr != null){
            if (curr.ticket.getTicketID() == id){
                return true;
            }
            curr = curr.next;
        }
        return false;
    }
    // check if the seat is taken for this movie
    private boolean isSeatTaken(String movieName, String showTime, String seat){
        TicketList.Node curr = ticketList.head;
        while (curr != null){
            Ticket t = curr.ticket;
            if (t.getMovieName().equals(movieName) && t.getShowTime().equals(showTime) && t.getSeatNumber().equals(seat)){
                return true;
            }
            curr = curr.next;
        }
        return false;
    }
    // find the first empty seat
    private String findFreeSeat(String movieName, String showTime){
        for (int r = 0; r < ROWS; r++){
            for (int c = 1; c <= COLS; c++){
                String seat = (char) ('A' + r) + String.valueOf(c);
                if (!isSeatTaken(movieName, showTime, seat)){
                    return seat;
                }
            }
        }
        return null;
    }

    public TicketList getTicketList(){
        return ticketList;
    }
    public SeatQueue getSeatQueue(){
        return seatQueue;
    }
    public CancellationStack getCancellationStack(){
        return cancellationStack;
    }

    // cancel a ticket remove it from the list and push it to the stack
    public boolean cancelTicket(int ticketID){
        Ticket t = ticketList.findTicket(ticketID);
        if (t == null){
            return false;
        }
        ticketList.removeTicket(ticketID);
        cancellationStack.push(new CancellationRecord(t));
        return true;
    }
    // undo the last cancellation: pop from the stack and add the ticket back
    public CancellationRecord undoLastCancellation(){
        CancellationRecord rec = cancellationStack.pop();
        if (rec != null && rec.getTicket() != null){
            ticketList.addTicket(rec.getTicket());
        }
        return rec;
    }
    // take the first customer from the queue and give him the given seat
    public Ticket processWaitingCustomer(String seatNumber, String showTime, int ticketID){
        SeatRequest req = seatQueue.dequeue();
        if (req == null){
            return null;
        }
        Ticket newTicket = new Ticket("Customer" + req.getCustomerID(), req.getMovieName(), seatNumber, showTime, ticketID);
        ticketList.addTicket(newTicket);
        return newTicket;
    }

    public static void main(String[] args) {
        CinemaSystem system = new CinemaSystem();

        // 1) adding 10 tickets
        System.out.println("========== ADDING 10 TICKETS ==========");
        system.addTicket(new Ticket("Baran Mızrak","Interstellar","A1","22.00",123321));
        system.addTicket(new Ticket("Ahmet","Interstellar","A1","19.00",123322));
        system.addTicket(new Ticket("Mehmet","Interstellar","A1","21.00",123323));
        system.addTicket(new Ticket("Mustafa","Interstellar","A1","15.00",123324));
        system.addTicket(new Ticket("Ali","Interstellar","A1","18.00",123325));
        system.addTicket(new Ticket("Recep","Interstellar","A1","10.00",123326));
        system.addTicket(new Ticket("Kemal","Interstellar","A1","08.00",123327));
        system.addTicket(new Ticket("Ege","Interstellar","A1","13.00",123328));
        system.addTicket(new Ticket("Bilal","Interstellar","A1","17.00",123329));
        system.addTicket(new Ticket("Tuna","Interstellar","A1","23.00",123320));
        System.out.println();

        // 2) adding 5 seat requests
        System.out.println("========== ADDING 5 SEAT REQUESTS ==========");
        system.addSeatRequest(new SeatRequest(123321,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123322,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123323,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123324,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123325,"Interstellar"));
        System.out.println();

        // 3) adding 2 cancellation records
        System.out.println("========== ADDING 2 CANCELLATION RECORDS ==========");
        system.addCancellationRecord(new CancellationRecord("Baran Mızrak",123321));
        system.addCancellationRecord(new CancellationRecord("Kerem",123322));
        System.out.println();

        // 4) process 4 seat requests
        System.out.println("========== PROCESSING 4 SEAT REQUESTS ==========");
        system.processWaitingCustomer();
        system.processWaitingCustomer();
        system.processWaitingCustomer();
        system.processWaitingCustomer();
        System.out.println();

        // 5) print the final system state
        System.out.println("========== FINAL SYSTEM STATE ==========");
        system.printSystem();

        // 6) sort and print the tickets by show time
        System.out.println("========== TICKETS SORTED BY SHOW TIME ==========");
        system.sortTicketsByShowTime();
        system.printTickets();
    }
}
