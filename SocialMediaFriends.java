import java.util.ArrayList;
import java.util.Scanner;

public class SocialMediaFriends {
    static class User {
        int id, age; String name;
        ArrayList<Integer> friends = new ArrayList<>();
        User next;
        User(int id, String name, int age) { this.id = id; this.name = name; this.age = age; }
        public String toString() { return String.format("ID: %-4d Name: %-14s Age: %-3d Friends: %s", id, name, age, friends); }
    }

    private User head;

    void addUser(User u) {
        if (head == null) { head = u; return; }
        User t = head;
        while (t.next != null) t = t.next;
        t.next = u;
    }

    User findById(int id) {
        for (User t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }

    void searchByName(String name) {
        boolean found = false;
        for (User t = head; t != null; t = t.next)
            if (t.name.equalsIgnoreCase(name)) { System.out.println(t); found = true; }
        if (!found) System.out.println("No user found.");
    }

    boolean addFriend(int a, int b) {
        User u1 = findById(a), u2 = findById(b);
        if (u1 == null || u2 == null || a == b || u1.friends.contains(b)) return false;
        u1.friends.add(b); u2.friends.add(a);
        return true;
    }

    boolean removeFriend(int a, int b) {
        User u1 = findById(a), u2 = findById(b);
        if (u1 == null || u2 == null || !u1.friends.contains(b)) return false;
        u1.friends.remove(Integer.valueOf(b)); u2.friends.remove(Integer.valueOf(a));
        return true;
    }

    void mutualFriends(int a, int b) {
        User u1 = findById(a), u2 = findById(b);
        if (u1 == null || u2 == null) { System.out.println("User not found."); return; }
        boolean found = false;
        for (int f : u1.friends) {
            if (u2.friends.contains(f)) {
                User m = findById(f);
                System.out.println("Mutual friend: " + f + " (" + (m != null ? m.name : "?") + ")");
                found = true;
            }
        }
        if (!found) System.out.println("No mutual friends.");
    }

    void displayFriends(int id) {
        User u = findById(id);
        if (u == null) { System.out.println("User not found."); return; }
        if (u.friends.isEmpty()) { System.out.println(u.name + " has no friends yet."); return; }
        System.out.println("Friends of " + u.name + ":");
        for (int f : u.friends) { User x = findById(f); System.out.println("  " + f + " - " + (x != null ? x.name : "?")); }
    }

    void countFriends() {
        if (head == null) { System.out.println("No users."); return; }
        for (User t = head; t != null; t = t.next)
            System.out.println(t.name + " (ID " + t.id + "): " + t.friends.size() + " friend(s)");
    }

    static Scanner sc = new Scanner(System.in);
    static int readInt(String p) {
        while (true) { try { System.out.print(p); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); } }
    }
    static String readStr(String p) { System.out.print(p); return sc.nextLine().trim(); }

    public static void main(String[] args) {
        SocialMediaFriends net = new SocialMediaFriends();
        while (true) {
            System.out.println("\n--- Friend Connections ---\n1.Add User 2.Add Friend 3.Remove Friend 4.Mutual Friends"
                + "\n5.Display Friends 6.Search User 7.Count Friends 0.Exit");
            switch (readInt("Choice: ")) {
                case 1: {
                    int id = readInt("User ID: ");
                    if (net.findById(id) != null) { System.out.println("User ID already exists."); break; }
                    net.addUser(new User(id, readStr("Name: "), readInt("Age: ")));
                    break;
                }
                case 2: { int a = readInt("User 1 ID: "), b = readInt("User 2 ID: ");
                          System.out.println(net.addFriend(a, b) ? "Connected." : "Failed (invalid IDs or already friends)."); break; }
                case 3: { int a = readInt("User 1 ID: "), b = readInt("User 2 ID: ");
                          System.out.println(net.removeFriend(a, b) ? "Removed." : "Failed (not friends or invalid IDs)."); break; }
                case 4: { int a = readInt("User 1 ID: "), b = readInt("User 2 ID: "); net.mutualFriends(a, b); break; }
                case 5: net.displayFriends(readInt("User ID: ")); break;
                case 6: {
                    if (readInt("Search by 1.ID 2.Name: ") == 1) {
                        User u = net.findById(readInt("User ID: "));
                        System.out.println(u != null ? u : "No user found.");
                    } else net.searchByName(readStr("Name: "));
                    break;
                }
                case 7: net.countFriends(); break;
                case 0: return;
                default: System.out.println("Invalid choice.");
            }
        }
    }
}