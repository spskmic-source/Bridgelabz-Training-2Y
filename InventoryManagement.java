import java.util.Comparator;
import java.util.Scanner;

public class InventoryManagement {
    static class Node {
        String name; int id, quantity; double price; Node next;
        Node(String name, int id, int quantity, double price) {
            this.name = name; this.id = id; this.quantity = quantity; this.price = price;
        }
        public String toString() {
            return String.format("ID: %-5d Item: %-16s Qty: %-5d Price: %.2f", id, name, quantity, price);
        }
    }

    private Node head;

    int size() { int c = 0; for (Node t = head; t != null; t = t.next) c++; return c; }

    void addAtBeginning(Node n) { n.next = head; head = n; }

    void addAtEnd(Node n) {
        if (head == null) { head = n; return; }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    boolean addAtPosition(int pos, Node n) {
        if (pos < 1 || pos > size() + 1) return false;
        if (pos == 1) { addAtBeginning(n); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1; i++) t = t.next;
        n.next = t.next; t.next = n;
        return true;
    }

    boolean remove(int id) {
        if (head == null) return false;
        if (head.id == id) { head = head.next; return true; }
        Node t = head;
        while (t.next != null && t.next.id != id) t = t.next;
        if (t.next == null) return false;
        t.next = t.next.next;
        return true;
    }

    Node searchById(int id) {
        for (Node t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }

    Node searchByName(String name) {
        for (Node t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(name)) return t;
        return null;
    }

    boolean updateQuantity(int id, int qty) {
        Node n = searchById(id);
        if (n == null) return false;
        n.quantity = qty;
        return true;
    }

    double totalValue() {
        double sum = 0;
        for (Node t = head; t != null; t = t.next) sum += t.price * t.quantity;
        return sum;
    }

    void display() {
        if (head == null) { System.out.println("Inventory is empty."); return; }
        for (Node t = head; t != null; t = t.next) System.out.println(t);
    }

    void sort(boolean byName, boolean ascending) {
        Comparator<Node> c = byName
            ? (a, b) -> a.name.compareToIgnoreCase(b.name)
            : (a, b) -> Double.compare(a.price, b.price);
        if (!ascending) c = c.reversed();
        head = mergeSort(head, c);
    }

    private Node mergeSort(Node h, Comparator<Node> c) {
        if (h == null || h.next == null) return h;
        Node slow = h, fast = h.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Node right = slow.next;
        slow.next = null;
        return merge(mergeSort(h, c), mergeSort(right, c), c);
    }

    private Node merge(Node a, Node b, Comparator<Node> c) {
        Node dummy = new Node("", 0, 0, 0), t = dummy;
        while (a != null && b != null) {
            if (c.compare(a, b) <= 0) { t.next = a; a = a.next; }
            else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = (a != null) ? a : b;
        return dummy.next;
    }

    // ---------- Console UI ----------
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
        InventoryManagement inv = new InventoryManagement();
        while (true) {
            System.out.println("\n--- Inventory ---\n1.Add 2.Remove 3.Update Qty 4.Search 5.Total Value 6.Sort 7.Display 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    String name = readStr("Item Name: ");
                    int id = readInt("Item ID: ");
                    if (inv.searchById(id) != null) { System.out.println("Item ID already exists."); break; }
                    Node n = new Node(name, id, readInt("Quantity: "), readDouble("Price: "));
                    int where = readInt("Add at 1.Beginning 2.End 3.Position: ");
                    if (where == 1) inv.addAtBeginning(n);
                    else if (where == 2) inv.addAtEnd(n);
                    else if (where == 3) {
                        if (!inv.addAtPosition(readInt("Position: "), n)) System.out.println("Invalid position.");
                    } else System.out.println("Invalid option.");
                    break;
                }
                case 2: System.out.println(inv.remove(readInt("Item ID: ")) ? "Removed." : "Not found."); break;
                case 3: {
                    int id = readInt("Item ID: ");
                    System.out.println(inv.updateQuantity(id, readInt("New Quantity: ")) ? "Updated." : "Not found.");
                    break;
                }
                case 4: {
                    Node n = (readInt("Search by 1.ID 2.Name: ") == 1) ? inv.searchById(readInt("Item ID: "))
                                                                       : inv.searchByName(readStr("Item Name: "));
                    System.out.println(n != null ? n : "Not found.");
                    break;
                }
                case 5: System.out.printf("Total inventory value: %.2f%n", inv.totalValue()); break;
                case 6: {
                    boolean byName = readInt("Sort by 1.Name 2.Price: ") == 1;
                    boolean asc = readInt("Order 1.Ascending 2.Descending: ") == 1;
                    inv.sort(byName, asc);
                    inv.display();
                    break;
                }
                case 7: inv.display(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}