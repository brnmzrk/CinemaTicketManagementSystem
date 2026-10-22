public class Ticket {
    private int ticketID;
    private String customerName;
    private String movieName;
    private String seatNumber;
    private String showTime;

    public Ticket(String customerName, String movieName, String seatNumber, String showTime, int ticketID) {
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
        this.ticketID = ticketID;
    }

    // getters and setters methods
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public int getTicketID() {
        return ticketID;
    }

    public void setTicketID(int ticketID) {
        this.ticketID = ticketID;
    }

    @Override
    public String toString(){
        return "Ticket ID: " + ticketID + " | " +
                "Customer Name: " + customerName + " | " +
                "Movie Name: " + movieName + " | " +
                "Seat Number: " + seatNumber + " | " +
                "Show Time: " + showTime;
    }
}
