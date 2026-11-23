import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TicketReservation {
    static class Node {
        int ticketId, seat; String customer, movie, bookingTime; Node next;
        Node(int ticketId, String customer, String movie, int seat) {
            this.ticketId = ticketId; this.customer = customer; this.movie = movie; this.seat = seat;
            this.bookingTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
        }
        public String toString() {
            return String.format("Ticket: %-4d Customer: %-14s Movie: %-16s Seat: %-4d Booked: %s",
                ticketId, customer, movie, seat, bookingTime);
        }
    }

    private Node head, tail;

    Node findById(int id) {
        if (head == null) return null;
        Node t = head;
        do { if (t.ticketId == id) return t; t = t.next; } while (t != head);
        return null;
    }

    boolean seatTaken(String movie, int seat) {
        if (head == null) return false;
        Node t = head;
        do { if (t.movie.equalsIgnoreCase(movie) && t.seat == seat) return true; t = t.next; } while (t != head);
        return false;
    }

    void addAtEnd(Node n) {
        if (head == null) { n.next = n; head = tail = n; return; }
        tail.next = n; n.next = head; tail = n;
    }

    boolean remove(int id) {
        if (head == null) return false;
        Node prev = tail, cur = head;
        do {
            if (cur.ticketId == id) {
                if (cur == head && cur == tail) { head = tail = null; return true; }
                prev.next = cur.next;
                if (cur == head) head = cur.next;
                if (cur == tail) tail = prev;
                return true;
            }
            prev = cur; cur = cur.next;
        } while (cur != head);
        return false;
    }

    void display() {
        if (head == null) { System.out.println("No tickets booked."); return; }
        Node t = head;
        do { System.out.println(t); t = t.next; } while (t != head);
    }

    void searchByCustomer(String name) { search(name, true); }
    void searchByMovie(String movie) { search(movie, false); }

    private void search(String key, boolean byCustomer) {
        if (head == null) { System.out.println("No tickets booked."); return; }
        boolean found = false; Node t = head;
        do {
            if ((byCustomer ? t.customer : t.movie).equalsIgnoreCase(key)) { System.out.println(t); found = true; }
            t = t.next;
        } while (t != head);
        if (!found) System.out.println("No matching ticket.");
    }

    int count() {
        if (head == null) return 0;
        int c = 0; Node t = head;
        do { c++; t = t.next; } while (t != head);
        return c;
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        TicketReservation sys = new TicketReservation();
        while (true) {
            System.out.println("\n--- Ticket Reservation ---\n1.Book Ticket 2.Cancel Ticket 3.Display All"
                + "\n4.Search by Customer 5.Search by Movie 6.Total Tickets 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    int id = readInt("Ticket ID: ");
                    if (sys.findById(id) != null) { System.out.println("Ticket ID already exists."); break; }
                    String cust = readStr("Customer Name: "), movie = readStr("Movie Name: ");
                    int seat = readInt("Seat Number: ");
                    if (sys.seatTaken(movie, seat)) { System.out.println("Seat already booked for this movie."); break; }
                    sys.addAtEnd(new Node(id, cust, movie, seat));
                    System.out.println("Booked.");
                    break;
                }
                case 2: System.out.println(sys.remove(readInt("Ticket ID: ")) ? "Cancelled." : "Not found."); break;
                case 3: sys.display(); break;
                case 4: sys.searchByCustomer(readStr("Customer Name: ")); break;
                case 5: sys.searchByMovie(readStr("Movie Name: ")); break;
                case 6: System.out.println("Total booked tickets: " + sys.count()); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}