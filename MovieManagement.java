import java.util.Scanner;

public class MovieManagement {
    static class Node {
        String title, director; int year; double rating; Node next, prev;
        Node(String t, String d, int y, double r) { title = t; director = d; year = y; rating = r; }
        public String toString() {
            return String.format("%-20s | %-18s | %d | %.1f", title, director, year, rating);
        }
    }

    private Node head, tail;

    int size() { int c = 0; for (Node t = head; t != null; t = t.next) c++; return c; }

    void addAtBeginning(Node n) {
        if (head == null) head = tail = n;
        else { n.next = head; head.prev = n; head = n; }
    }

    void addAtEnd(Node n) {
        if (tail == null) head = tail = n;
        else { tail.next = n; n.prev = tail; tail = n; }
    }

    boolean addAtPosition(int pos, Node n) {
        int size = size();
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(n); return true; }
        if (pos == size + 1) { addAtEnd(n); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1; i++) t = t.next;
        n.next = t.next; n.prev = t;
        t.next.prev = n; t.next = n;
        return true;
    }

    boolean remove(String title) {
        for (Node t = head; t != null; t = t.next) {
            if (t.title.equalsIgnoreCase(title)) {
                if (t.prev != null) t.prev.next = t.next; else head = t.next;
                if (t.next != null) t.next.prev = t.prev; else tail = t.prev;
                return true;
            }
        }
        return false;
    }

    void searchByDirector(String d) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next)
            if (t.director.equalsIgnoreCase(d)) { System.out.println(t); found = true; }
        if (!found) System.out.println("No movie found.");
    }

    void searchByRating(double r) {
        boolean found = false;
        for (Node t = head; t != null; t = t.next)
            if (t.rating == r) { System.out.println(t); found = true; }
        if (!found) System.out.println("No movie found.");
    }

    void displayForward() {
        if (head == null) { System.out.println("No movies."); return; }
        for (Node t = head; t != null; t = t.next) System.out.println(t);
    }

    void displayReverse() {
        if (tail == null) { System.out.println("No movies."); return; }
        for (Node t = tail; t != null; t = t.prev) System.out.println(t);
    }

    boolean updateRating(String title, double rating) {
        for (Node t = head; t != null; t = t.next)
            if (t.title.equalsIgnoreCase(title)) { t.rating = rating; return true; }
        return false;
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static double readDouble(String p) {
        while (true) { try { System.out.print(p); return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        MovieManagement list = new MovieManagement();
        while (true) {
            System.out.println("\n--- Movie Management ---\n1.Add 2.Remove 3.Search by Director 4.Search by Rating"
                + "\n5.Display Forward 6.Display Reverse 7.Update Rating 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    Node n = new Node(readStr("Title: "), readStr("Director: "), readInt("Year: "), readDouble("Rating: "));
                    int where = readInt("Add at 1.Beginning 2.End 3.Position: ");
                    if (where == 1) list.addAtBeginning(n);
                    else if (where == 2) list.addAtEnd(n);
                    else if (where == 3) {
                        if (!list.addAtPosition(readInt("Position: "), n)) System.out.println("Invalid position.");
                    } else System.out.println("Invalid option.");
                    break;
                }
                case 2: System.out.println(list.remove(readStr("Title: ")) ? "Removed." : "Not found."); break;
                case 3: list.searchByDirector(readStr("Director: ")); break;
                case 4: list.searchByRating(readDouble("Rating: ")); break;
                case 5: list.displayForward(); break;
                case 6: list.displayReverse(); break;
                case 7: {
                    String t = readStr("Title: ");
                    System.out.println(list.updateRating(t, readDouble("New Rating: ")) ? "Updated." : "Not found.");
                    break;
                }
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}