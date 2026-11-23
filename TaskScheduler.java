import java.util.Scanner;

public class TaskScheduler {
    static class Node {
        int id, priority; String name, dueDate; Node next;
        Node(int id, String name, int priority, String dueDate) {
            this.id = id; this.name = name; this.priority = priority; this.dueDate = dueDate;
        }
        public String toString() {
            return String.format("ID: %-4d Task: %-18s Priority: %-3d Due: %s", id, name, priority, dueDate);
        }
    }

    private Node head, tail, current;

    int size() {
        if (head == null) return 0;
        int c = 0; Node t = head;
        do { c++; t = t.next; } while (t != head);
        return c;
    }

    void addAtBeginning(Node n) {
        if (head == null) { n.next = n; head = tail = current = n; return; }
        n.next = head; head = n; tail.next = head;
    }

    void addAtEnd(Node n) {
        if (head == null) { addAtBeginning(n); return; }
        tail.next = n; n.next = head; tail = n;
    }

    boolean addAtPosition(int pos, Node n) {
        int size = size();
        if (pos < 1 || pos > size + 1) return false;
        if (pos == 1) { addAtBeginning(n); return true; }
        if (pos == size + 1) { addAtEnd(n); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1; i++) t = t.next;
        n.next = t.next; t.next = n;
        return true;
    }

    boolean remove(int id) {
        if (head == null) return false;
        Node prev = tail, cur = head;
        do {
            if (cur.id == id) {
                if (cur == head && cur == tail) { head = tail = current = null; return true; }
                prev.next = cur.next;
                if (cur == head) head = cur.next;
                if (cur == tail) tail = prev;
                if (current == cur) current = cur.next;
                return true;
            }
            prev = cur; cur = cur.next;
        } while (cur != head);
        return false;
    }

    void viewCurrentAndMoveNext() {
        if (current == null) { System.out.println("No tasks."); return; }
        System.out.println("Current task: " + current);
        current = current.next;
        System.out.println("Next task   : " + current);
    }

    void display() {
        if (head == null) { System.out.println("No tasks."); return; }
        Node t = head;
        do { System.out.println(t); t = t.next; } while (t != head);
    }

    void searchByPriority(int p) {
        if (head == null) { System.out.println("No tasks."); return; }
        boolean found = false; Node t = head;
        do { if (t.priority == p) { System.out.println(t); found = true; } t = t.next; } while (t != head);
        if (!found) System.out.println("No task with that priority.");
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        TaskScheduler list = new TaskScheduler();
        while (true) {
            System.out.println("\n--- Task Scheduler ---\n1.Add 2.Remove 3.View Current & Move Next 4.Display All 5.Search by Priority 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    Node n = new Node(readInt("Task ID: "), readStr("Task Name: "), readInt("Priority: "), readStr("Due Date: "));
                    int where = readInt("Add at 1.Beginning 2.End 3.Position: ");
                    if (where == 1) list.addAtBeginning(n);
                    else if (where == 2) list.addAtEnd(n);
                    else if (where == 3) {
                        if (!list.addAtPosition(readInt("Position: "), n)) System.out.println("Invalid position.");
                    } else System.out.println("Invalid option.");
                    break;
                }
                case 2: System.out.println(list.remove(readInt("Task ID: ")) ? "Removed." : "Not found."); break;
                case 3: list.viewCurrentAndMoveNext(); break;
                case 4: list.display(); break;
                case 5: list.searchByPriority(readInt("Priority: ")); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}