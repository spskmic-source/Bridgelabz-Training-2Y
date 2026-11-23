import java.util.Scanner;

public class StudentRecords {
    static class Node {
        int roll, age; String name, grade; Node next;
        Node(int roll, String name, int age, String grade) {
            this.roll = roll; this.name = name; this.age = age; this.grade = grade;
        }
        public String toString() {
            return String.format("Roll: %-5d Name: %-15s Age: %-3d Grade: %s", roll, name, age, grade);
        }
    }

    private Node head;

    private boolean exists(int roll) { return search(roll) != null; }

    void addAtBeginning(Node n) { n.next = head; head = n; }

    void addAtEnd(Node n) {
        if (head == null) { head = n; return; }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    boolean addAtPosition(int pos, Node n) {           
        if (pos < 1) return false;
        if (pos == 1) { addAtBeginning(n); return true; }
        Node t = head;
        for (int i = 1; i < pos - 1 && t != null; i++) t = t.next;
        if (t == null) return false;
        n.next = t.next; t.next = n;
        return true;
    }

    boolean delete(int roll) {
        if (head == null) return false;
        if (head.roll == roll) { head = head.next; return true; }
        Node t = head;
        while (t.next != null && t.next.roll != roll) t = t.next;
        if (t.next == null) return false;
        t.next = t.next.next;
        return true;
    }

    Node search(int roll) {
        for (Node t = head; t != null; t = t.next) if (t.roll == roll) return t;
        return null;
    }

    void display() {
        if (head == null) { System.out.println("No records."); return; }
        for (Node t = head; t != null; t = t.next) System.out.println(t);
    }

    boolean updateGrade(int roll, String grade) {
        Node n = search(roll);
        if (n == null) return false;
        n.grade = grade;
        return true;
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) {
            try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        StudentRecords list = new StudentRecords();
        while (true) {
            System.out.println("\n--- Student Records ---\n1.Add 2.Delete 3.Search 4.Display 5.Update Grade 0.Exit");
            int ch = readInt("Choice: ");
            switch (ch) {
                case 1: {
                    int roll = readInt("Roll No: ");
                    if (list.exists(roll)) { System.out.println("Roll number already exists."); break; }
                    Node n = new Node(roll, readStr("Name: "), readInt("Age: "), readStr("Grade: "));
                    int where = readInt("Add at 1.Beginning 2.End 3.Position: ");
                    if (where == 1) list.addAtBeginning(n);
                    else if (where == 2) list.addAtEnd(n);
                    else if (where == 3) {
                        if (!list.addAtPosition(readInt("Position: "), n)) System.out.println("Invalid position.");
                    } else { System.out.println("Invalid option."); break; }
                    System.out.println("Done.");
                    break;
                }
                case 2: System.out.println(list.delete(readInt("Roll No: ")) ? "Deleted." : "Not found."); break;
                case 3: {
                    Node n = list.search(readInt("Roll No: "));
                    System.out.println(n != null ? n : "Not found.");
                    break;
                }
                case 4: list.display(); break;
                case 5: {
                    int r = readInt("Roll No: ");
                    System.out.println(list.updateGrade(r, readStr("New Grade: ")) ? "Updated." : "Not found.");
                    break;
                }
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}