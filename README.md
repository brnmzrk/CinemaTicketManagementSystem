# Cinema Ticket and Seat Management System

This project was developed for the **Data Structures and Algorithms** course (Topic 4: Cinema Ticket and Seat Management).

The main goal of the project is to manage cinema ticket reservations, a customer waiting line, and ticket cancellations by implementing custom data structures from scratch in Java without using built-in `java.util` collection classes (`ArrayList`, `LinkedList`, `Queue`, `Stack`).

## Data Structures Used

- **Singly Linked List (`TicketList` & `Ticket`):**
  Stores active ticket reservations. Supports adding new tickets (`addTicket`), cancelling/removing tickets by ID (`removeTicket`), searching by ticket ID (`findTicket`), printing all tickets (`printList`), and sorting tickets by show time using **Bubble Sort** (`sortTicketsByShowTime`).

- **Queue — FIFO (`SeatQueue` & `SeatRequest`):**
  Manages customers waiting for a seat using a pointer-based (`front` and `rear`) first-in, first-out queue. Supports `enqueue`, `dequeue`, `peek`, and `size`.

- **Stack — LIFO (`CancellationStack` & `CancellationRecord`):**
  Keeps track of cancelled tickets using a pointer-based (`top`) last-in, first-out stack. Supports `push`, `pop`, and `peek` so that the most recent cancellation can be undone and restored back to the active ticket list.

- **System Controller (`CinemaSystem`):**
  Combines all three data structures in a single system, handles seat availability checks, assigns the first available seat to waiting customers (`processWaitingCustomer`), cancels tickets (`cancelTicket`), and restores cancelled tickets (`undoLastCancellation`).

## Project Files

- `src/Ticket.java` & `src/TicketList.java` — Singly linked list implementation for tickets
- `src/SeatRequest.java` & `src/SeatQueue.java` — FIFO queue implementation for waiting customers
- `src/CancellationRecord.java` & `src/CancellationStack.java` — LIFO stack implementation for cancelled tickets
- `src/CinemaSystem.java` — Main system class connecting the list, queue, and stack
- `src/TicketListDemo.java`, `src/SeatQueueDemo.java`, `src/CancellationStackDemo.java`, `src/CinemaSystemDemo.java` — Console test classes for each part of the assignment
- `src/CinemaGUI.java` — Java Swing graphical user interface with dark/light mode, hall selection (IMAX, Dolby, VIP), seat map, movie posters (`posters/`), and e-ticket preview

## How to Run

1. Open the project in **IntelliJ IDEA**.
2. To test the console outputs required by the project guidelines, run `CinemaSystemDemo.java` (or the individual `*Demo.java` files).
3. To use the graphical interface, run `CinemaGUI.java`.
