public class CinemaSystemDemo {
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
