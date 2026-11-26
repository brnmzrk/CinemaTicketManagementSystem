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
}
