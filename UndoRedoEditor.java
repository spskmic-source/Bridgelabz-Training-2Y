import java.util.Scanner;

public class UndoRedoEditor {
    static class Node {
        String text; Node next, prev;
        Node(String text) { this.text = text; }
    }

    private static final int MAX_HISTORY = 10;   // keep last 10 states
    private Node head, current;

    UndoRedoEditor() { head = current = new Node(""); }   

    int size() { int c = 0; for (Node t = head; t != null; t = t.next) c++; return c; }

    void addState(String text) {
        current.next = null;                      
        Node n = new Node(text);
        n.prev = current; current.next = n; current = n;
        while (size() > MAX_HISTORY) { head = head.next; head.prev = null; }   
    }

    void type(String word) {
        String t = current.text;
        addState(t.isEmpty() ? word : t + " " + word);
    }

    boolean undo() {
        if (current.prev == null) return false;
        current = current.prev;
        return true;
    }

    boolean redo() {
        if (current.next == null) return false;
        current = current.next;
        return true;
    }

    void display() { System.out.println("Current text: \"" + current.text + "\""); }

    void showHistory() {
        int i = 1;
        for (Node t = head; t != null; t = t.next, i++)
            System.out.println((t == current ? " > " : "   ") + i + ". \"" + t.text + "\"");
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }

    public static void main(String[] args) {
        UndoRedoEditor ed = new UndoRedoEditor();
        while (true) {
            System.out.println("\n--- Text Editor ---\n1.Type 2.Undo 3.Redo 4.Show Text 5.Show History 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: System.out.print("Enter text to add: "); ed.type(sc.nextLine().trim()); ed.display(); break;
                case 2: System.out.println(ed.undo() ? "Undone." : "Nothing to undo."); ed.display(); break;
                case 3: System.out.println(ed.redo() ? "Redone." : "Nothing to redo."); ed.display(); break;
                case 4: ed.display(); break;
                case 5: ed.showHistory(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}