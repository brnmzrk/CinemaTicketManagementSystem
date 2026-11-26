public class TicketListDemo {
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
