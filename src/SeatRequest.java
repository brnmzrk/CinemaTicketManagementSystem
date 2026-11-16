import java.util.Date;

public class SeatRequest {
    int customerID;
    String movieName;
    long requestTime;

    public SeatRequest(int customerID, String movieName) {
        this.customerID = customerID;
        this.movieName = movieName;
        this.requestTime = System.currentTimeMillis();
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public long getRequestTime() {
        return requestTime;
    }

    public void setRequestTime(long requestTime) {
        this.requestTime = requestTime;
    }
    @Override
    public String toString(){
        return "Customer ID: " + customerID + " | " +
                "Movie Name: " + movieName + " | " +
                "Request Time: " + requestTime;
    }
}
