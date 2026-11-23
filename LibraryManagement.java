import java.util.Scanner;

public class LibraryManagement {
    static class Node {
        String title, author, genre; int id; boolean available = true; Node next, prev;
        Node(String title, String author, String genre, int id, boolean available) {
            this.title = title; this.author = author; this.genre = genre; this.id = id; this.available = available;
        }
        public String toString() {
            return String.format("ID: %-4d | %-20s | %-16s | %-10s | %s",
                id, title, author, genre, available ? "Available" : "Issued");
        }
    }

    private Node head, tail;

    int count() { int c = 0; for (Node t = head; t != null; t = t.next) c++; return c; }

    void addAtBeginning(Node n) {
        if (head == null) head = tail = n;
        else { n.next = head; head.prev = n; head = n; }
    }

    void addAtEnd(Node n) {
        if (tail == null) head = tail = n;
        else { tail.next = n; n.prev = tail; tail = n; }
    }

    boolean addAtPosition(int pos, Node n) {
        int size = count();
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(n); return true; }
        if (pos == size + 1) { addAtEnd(n); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1; i++) t = t.next;
        n.next = t.next; n.prev = t;
        t.next.prev = n; t.next = n;
        return true;
    }

    Node findById(int id) {
        for (Node t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }

    boolean remove(int id) {
        Node t = findById(id);
        if (t == null) return false;
        if (t.prev != null) t.prev.next = t.next; else head = t.next;
        if (t.next != null) t.next.prev = t.prev; else tail = t.prev;
        return true;
    }

    void searchByTitle(String title) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next)
            if (t.title.equalsIgnoreCase(title)) { System.out.println(t); found = true; }
        if (!found) System.out.println("No book found.");
    }

    void searchByAuthor(String author) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next)
            if (t.author.equalsIgnoreCase(author)) { System.out.println(t); found = true; }
        if (!found) System.out.println("No book found.");
    }

    boolean updateAvailability(int id, boolean status) {
        Node n = findById(id);
        if (n == null) return false;
        n.available = status;
        return true;
    }

    void displayForward() {
        if (head == null) { System.out.println("Library is empty."); return; }
        for (Node t = head; t != null; t = t.next) System.out.println(t);
    }

    void displayReverse() {
        if (tail == null) { System.out.println("Library is empty."); return; }
        for (Node t = tail; t != null; t = t.prev) System.out.println(t);
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        LibraryManagement lib = new LibraryManagement();
        while (true) {
            System.out.println("\n--- Library ---\n1.Add 2.Remove 3.Search by Title 4.Search by Author"
                + "\n5.Update Availability 6.Display Forward 7.Display Reverse 8.Count 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    String title = readStr("Title: "), author = readStr("Author: "), genre = readStr("Genre: ");
                    int id = readInt("Book ID: ");
                    if (lib.findById(id) != null) { System.out.println("Book ID already exists."); break; }
                    Node n = new Node(title, author, genre, id, true);
                    int where = readInt("Add at 1.Beginning 2.End 3.Position: ");
                    if (where == 1) lib.addAtBeginning(n);
                    else if (where == 2) lib.addAtEnd(n);
                    else if (where == 3) {
                        if (!lib.addAtPosition(readInt("Position: "), n)) System.out.println("Invalid position.");
                    } else System.out.println("Invalid option.");
                    break;
                }
                case 2: System.out.println(lib.remove(readInt("Book ID: ")) ? "Removed." : "Not found."); break;
                case 3: lib.searchByTitle(readStr("Title: ")); break;
                case 4: lib.searchByAuthor(readStr("Author: ")); break;
                case 5: {
                    int id = readInt("Book ID: ");
                    boolean avail = readInt("1.Available 2.Issued: ") == 1;
                    System.out.println(lib.updateAvailability(id, avail) ? "Updated." : "Not found.");
                    break;
                }
                case 6: lib.displayForward(); break;
                case 7: lib.displayReverse(); break;
                case 8: System.out.println("Total books: " + lib.count()); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}