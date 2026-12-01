//-------------------------
// Data Models
//-------------------------
class Book {
    int bookId;
    String title;
    String author;
    double price;

    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString() {
        return "[" + bookId + "] " + title + " (Rs. " + price + ")";
    }
}

// Node for Singly Linked List 
class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List 
class HistoryNode {
    Book data;
    HistoryNode prev;
    HistoryNode next;

    public HistoryNode(Book data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

// ---------------------------------------------------------------
// Library: Task 1 (Singly Linked List) and Task 2 (Recursion)
// ---------------------------------------------------------------
class Library {

    // Task 1: remove duplicates from a SORTED singly linked list, in-place, O(1) space
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next; // bypass the duplicate node
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // Task 2: recursive, case-insensitive partial title search
    // Prints every match and returns total matches (no while / for loops)
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null || query == null) {
            return 0; // base case: end of list
        }
        int count = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }
        return count + searchByTitleRecursive(head.next, query);
    }

    // Helper: print the catalog in the sample output format
    public static void displayCatalog(BookNode head) {
        BookNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}

// ---------------------------------------------------------------
// Task 3: Browsing History (Doubly Linked List)
// ---------------------------------------------------------------
class ReadingHistory {
    private HistoryNode head;
    private HistoryNode tail;

    // Insert at the end in O(1)
    public void addHistory(Book book) {
        HistoryNode newNode = new HistoryNode(book);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Delete node by bookId; handles head, tail and middle
    public boolean removeHistory(int bookId) {
        HistoryNode current = head;
        while (current != null) {
            if (current.data.bookId == bookId) {
                if (current == head && current == tail) {   // only node
                    head = tail = null;
                } else if (current == head) {               // first node
                    head = head.next;
                    head.prev = null;
                } else if (current == tail) {               // last node
                    tail = tail.prev;
                    tail.next = null;
                } else {                                    // middle node
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // Oldest to newest
    public void displayForward() {
        if (head == null) {
            System.out.println("History is empty");
            return;
        }
        System.out.print("History (Forward):  ");
        HistoryNode temp = head;
        while (temp != null) {
            System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
            if (temp.next != null) {
                System.out.print(" <-> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    // Newest to oldest
    public void displayBackward() {
        if (tail == null) {
            System.out.println("History is empty");
            return;
        }
        System.out.print("History (Backward): ");
        HistoryNode temp = tail;
        while (temp != null) {
            System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
            if (temp.prev != null) {
                System.out.print(" <-> ");
            }
            temp = temp.prev;
        }
        System.out.println();
    }
}

// ---------------------------------------------------------------
// Task 4: Book Return Drop-Box (Stack - LIFO, linked list based)
// ---------------------------------------------------------------
class ReturnStack {
    private BookNode top;

    // Push in O(1)
    public void returnBook(Book book) {
        BookNode newNode = new BookNode(book);
        newNode.next = top;
        top = newNode;
    }

    // Pop in O(1)
    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }
        Book book = top.data;
        top = top.next;
        return book;
    }

    // Peek without removing
    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }
        return top.data;
    }
}

// ---------------------------------------------------------------
// Task 5: Student Reservation Waitlist (Queue - FIFO, linked list based)
// ---------------------------------------------------------------
class ReservationQueue {

    private static class StudentNode {
        String name;
        StudentNode next;

        StudentNode(String name) {
            this.name = name;
        }
    }

    private StudentNode front;
    private StudentNode rear;

    // Enqueue at rear in O(1)
    public void joinWaitlist(String studentName) {
        StudentNode newNode = new StudentNode(studentName);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Dequeue from front in O(1)
    public String allocateBook() {
        if (front == null) {
            return null;
        }
        String name = front.name;
        front = front.next;
        if (front == null) {
            rear = null; // queue became empty
        }
        return name;
    }

    // Print from front to rear
    public void displayWaitlist() {
        if (front == null) {
            System.out.println("Waitlist is empty");
            return;
        }
        System.out.print("Current Waitlist: ");
        StudentNode temp = front;
        while (temp != null) {
            System.out.print(temp.name);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}

// ---------------------------------------------------------------
// Main: runs the sample test case
// ---------------------------------------------------------------
public class Main {
    public static void main(String[] args) {

        // Initial input: sorted SLL, 6 books, ID 101 duplicated
        Book b101  = new Book(101, "Data Structures", "Mark", 400.0);
        Book b101d = new Book(101, "Data Structures", "Mark", 400.0); // duplicate
        Book b102  = new Book(102, "Java Basics", "James", 300.0);
        Book b103  = new Book(103, "Python Guide", "Guido", 600.0);
        Book b104  = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b105  = new Book(105, "Computer Networks", "Andrew", 700.0);

        BookNode head = new BookNode(b101);
        head.next = new BookNode(b101d);
        head.next.next = new BookNode(b102);
        head.next.next.next = new BookNode(b103);
        head.next.next.next.next = new BookNode(b104);
        head.next.next.next.next.next = new BookNode(b105);

        // 1. Remove duplicates (Singly Linked List)
        System.out.println("1. After Task 1 (Remove Duplicates - SLL):");
        head = Library.removeDuplicates(head);
        System.out.println("Unique Catalog:");
        Library.displayCatalog(head);

        // 2. Recursive search
        System.out.println("\n2. After Task 2 (Recursive Search for \"data\"):");
        System.out.println("Recursive Search Results for 'data':");
        int total = Library.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + total);

        // 3. Browsing history (Doubly Linked List)
        System.out.println("\n3. After Task 3 (Browsing History - DLL):");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b101);
        history.addHistory(b102);
        history.addHistory(b104);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        // 4. Return drop-box (Stack)
        System.out.println("\n4. After Task 4 (Book Return Drop-Box - Stack):");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b101);
        dropBox.returnBook(b103);
        dropBox.returnBook(b105);
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());

        // 5. Reservation waitlist (Queue)
        System.out.println("\n5. After Task 5 (Reservation Waitlist - Queue):");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + waitlist.allocateBook());
        waitlist.displayWaitlist();
    }
}
