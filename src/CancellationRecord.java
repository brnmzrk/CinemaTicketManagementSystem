import java.util.Date;

public class CancellationRecord {
    // variables
    int ticketId;
    String customerName;
    long cancellationTime;

    // constructor
    public CancellationRecord(String customerName, int ticketId) {
        this.customerName = customerName;
        this.ticketId = ticketId;
        this.cancellationTime = System.currentTimeMillis();
    }

    // keep the cancelled ticket
    Ticket ticket;

    public CancellationRecord(Ticket ticket) {
        this(ticket.getCustomerName(), ticket.getTicketID());
        this.ticket = ticket;
    }

    public Ticket getTicket() {
        return ticket;
    }

    // getters and setters
    public long getCancellationTime() {
        return cancellationTime;
    }

    public void setCancellationTime(long cancellationTime) {
        this.cancellationTime = cancellationTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    @Override
    // toString method
    public String toString(){
        Date date = new Date(cancellationTime);
        return "Ticket ID: " + ticketId + " | " +
                "Customer Name: " + customerName + " | " +
                "Cancellation Time: " + date.toString();
    }
}
