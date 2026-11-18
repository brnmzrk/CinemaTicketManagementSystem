import java.util.Date;

public class CancellationRecord {
    int ticketId;
    String customerName;
    long cancellationTime;

    public CancellationRecord(String customerName, int ticketId) {
        this.customerName = customerName;
        this.ticketId = ticketId;
        this.cancellationTime = System.currentTimeMillis();
    }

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
    public String toString(){
        Date date = new Date(cancellationTime);
        return "Ticket ID: " + ticketId + " | " +
                "Customer Name: " + customerName + " | " +
                "Cancellation Time: " + date.toString();
    }
}
