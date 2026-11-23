import java.util.Scanner;

public class RoundRobinScheduler {
    static class Node {
        int pid, burst, priority, remaining; Node next;
        Node(int pid, int burst, int priority) {
            this.pid = pid; this.burst = burst; this.priority = priority; this.remaining = burst;
        }
        public String toString() {
            return String.format("P%d(remaining=%d, priority=%d)", pid, remaining, priority);
        }
    }

    private Node tail;                      
    boolean isEmpty() { return tail == null; }

    boolean exists(int pid) {
        if (tail == null) return false;
        Node t = tail.next;
        do { if (t.pid == pid) return true; t = t.next; } while (t != tail.next);
        return false;
    }

    void addAtEnd(Node n) {
        if (tail == null) { n.next = n; tail = n; return; }
        n.next = tail.next; tail.next = n; tail = n;
    }

    boolean remove(int pid) {
        if (tail == null) return false;
        Node prev = tail, cur = tail.next;
        do {
            if (cur.pid == pid) { unlink(prev, cur); return true; }
            prev = cur; cur = cur.next;
        } while (prev != tail);
        return false;
    }

    private void unlink(Node prev, Node cur) {
        if (cur.next == cur) { tail = null; return; }
        prev.next = cur.next;
        if (cur == tail) tail = prev;
    }

    void display() {
        if (tail == null) { System.out.println("  (queue empty)"); return; }
        Node t = tail.next;
        StringBuilder sb = new StringBuilder("  ");
        do { sb.append(t).append(" -> "); t = t.next; } while (t != tail.next);
        System.out.println(sb.append("(back to head)"));
    }

    void simulate(int quantum) {
        if (tail == null) { System.out.println("No processes."); return; }
        int n = 0;
        Node t = tail.next;
        do { n++; t.remaining = t.burst; t = t.next; } while (t != tail.next);

        int time = 0, round = 1;
        double totalWait = 0, totalTat = 0;
        System.out.println("\nTime quantum = " + quantum);
        System.out.printf("%-6s %-8s %-12s %-12s%n", "PID", "Burst", "Waiting", "Turnaround");

        while (tail != null) {
            int count = 0;
            Node c = tail.next;
            do { count++; c = c.next; } while (c != tail.next);

            Node prev = tail, cur = tail.next;
            for (int i = 0; i < count; i++) {
                Node next = cur.next;
                int run = Math.min(quantum, cur.remaining);
                time += run; cur.remaining -= run;
                if (cur.remaining == 0) {
                    int tat = time, wait = tat - cur.burst;     // arrival time = 0
                    totalTat += tat; totalWait += wait;
                    System.out.printf("P%-5d %-8d %-12d %-12d%n", cur.pid, cur.burst, wait, tat);
                    unlink(prev, cur);
                } else prev = cur;
                cur = next;
            }
            System.out.println("After round " + (round++) + " (time=" + time + "):");
            display();
        }
        System.out.printf("%nAverage Waiting Time    : %.2f%n", totalWait / n);
        System.out.printf("Average Turnaround Time : %.2f%n", totalTat / n);
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }

    public static void main(String[] args) {
        RoundRobinScheduler rr = new RoundRobinScheduler();
        while (true) {
            System.out.println("\n--- Round Robin ---\n1.Add Process 2.Remove Process 3.Display 4.Simulate 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    int pid = readInt("Process ID: ");
                    if (rr.exists(pid)) { System.out.println("Process ID already exists."); break; }
                    int burst = readInt("Burst Time: ");
                    if (burst <= 0) { System.out.println("Burst time must be positive."); break; }
                    rr.addAtEnd(new Node(pid, burst, readInt("Priority: ")));
                    break;
                }
                case 2: System.out.println(rr.remove(readInt("Process ID: ")) ? "Removed." : "Not found."); break;
                case 3: rr.display(); break;
                case 4: {
                    int q = readInt("Time Quantum: ");
                    if (q <= 0) System.out.println("Quantum must be positive.");
                    else rr.simulate(q);      
                    break;
                }
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}