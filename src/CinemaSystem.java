public class CinemaSystem {
    // declare the objects from classes
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;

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
        Ticket newTicket = new Ticket("Customer" + req.customerID,req.getMovieName(),"A1","20.00",req.getCustomerID());

        ticketList.addTicket(newTicket);
    }
    // print all
    public void printSystem(){
        System.out.println("-----------ACTİVE TİCKETS------------");
        ticketList.printList();

        System.out.println("-----------WAITING QUEUE------------");
        seatQueue.printQueue();

        System.out.println("-----------CANCELLATION HISTORY------------");
        cancellationStack.printStack();
    }
    // sorting by show time
    public void sortTicketsByShowTime(){
        ticketList.sortTicketsByShowTime();
    }

    public static void main(String[] args) {
        CinemaSystem system = new CinemaSystem();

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

        system.addSeatRequest(new SeatRequest(123321,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123322,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123323,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123324,"Interstellar"));
        system.addSeatRequest(new SeatRequest(123325,"Interstellar"));
        System.out.println();

        system.addCancellationRecord(new CancellationRecord("Baran Mızrak",123321));
        system.addCancellationRecord(new CancellationRecord("Kerem",123322));
        System.out.println();

        system.processWaitingCustomer();
        system.processWaitingCustomer();
        system.processWaitingCustomer();
        system.processWaitingCustomer();

        system.sortTicketsByShowTime();

        system.printSystem();
    }
}
