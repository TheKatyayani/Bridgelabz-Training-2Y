import java.util.Scanner;

// Data Models (Given in PDF Page 3)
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

// Node for Singly Linked List (Tasks 1 & 2)
class BookNode {
    Book data;
    BookNode next;

    public BookNode(Book data) {
        this.data = data;
        this.next = null;
    }
}

// Node for Doubly Linked List (Task 3)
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

public class Main {

    // ==================== TASK 1: REMOVE DUPLICATES (SLL) ====================
    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;

        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // ==================== TASK 2: RECURSIVE SEARCH ====================
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int count = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    // ==================== TASK 3: BROWSING HISTORY (DLL) ====================
    static class ReadingHistory {
        HistoryNode head;
        HistoryNode tail;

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

        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current == head) {
                        head = current.next;
                    }
                    if (current == tail) {
                        tail = current.prev;
                    }
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    }
                    if (current.next != null) {
                        current.next.prev = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        public void displayForward() {
            HistoryNode current = head;
            System.out.print("History (Forward): ");

            while (current != null) {
                System.out.print("[" + current.data.bookId + "] " + current.data.title);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }

        public void displayBackward() {
            HistoryNode current = tail;
            System.out.print("History (Backward): ");

            while (current != null) {
                System.out.print("[" + current.data.bookId + "] " + current.data.title);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }

    // ==================== TASK 4: BOOK RETURN DROP-BOX (STACK)
    // ====================
    static class ReturnStack {
        BookNode top;

        public void returnBook(Book book) {
            BookNode newNode = new BookNode(book);
            newNode.next = top;
            top = newNode;
        }

        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book book = top.data;
            top = top.next;
            return book;
        }

        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }

    // ==================== TASK 5: RESERVATION WAITLIST (QUEUE)
    // ====================
    static class ReservationQueue {

        static class StudentNode {
            String name;
            StudentNode next;

            StudentNode(String name) {
                this.name = name;
            }
        }

        StudentNode front;
        StudentNode rear;

        public void joinWaitlist(String studentName) {
            StudentNode newNode = new StudentNode(studentName);

            if (rear == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
        }

        public String allocateBook() {
            if (front == null) {
                return null;
            }
            String name = front.name;
            front = front.next;

            if (front == null) {
                rear = null;
            }
            return name;
        }

        public void displayWaitlist() {
            StudentNode current = front;
            System.out.print("Current Waitlist: ");

            while (current != null) {
                System.out.print(current.name);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    // Helper method to find a Book by ID from the catalog
    public static Book findBookById(BookNode head, int id) {
        BookNode temp = head;
        while (temp != null) {
            if (temp.data.bookId == id) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int num = sc.nextInt();
        sc.nextLine();
        return num;
    }

    // ==================== MAIN METHOD WITH USER INPUT ====================
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- INPUT FOR CATALOG (TASKS 1 & 2) ---
        System.out.print("Enter number of books to scan (sorted by Book ID): ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume leftover newline

        BookNode head = null;
        BookNode tail = null;

        for (int i = 1; i <= n; i++) {
            System.out.println("\nEnter details for Book " + i + ":");
            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            Book newBook = new Book(id, title, author, price);
            BookNode newNode = new BookNode(newBook);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // --- TASK 1: REMOVE DUPLICATES ---
        System.out.println("\n--- 1. UNIQUE CATALOG ---");
        head = removeDuplicates(head);
        BookNode curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");

        // --- TASK 2: RECURSIVE SEARCH ---
        System.out.println("\n--- 2. RECURSIVE SEARCH ---");
        System.out.print("Enter keyword to search in book titles: ");
        String query = sc.nextLine();
        int total = searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + total);

        // --- TASK 3: BROWSING HISTORY (DLL) ---
        System.out.println("\n--- 3. BROWSING HISTORY ---");
        ReadingHistory history = new ReadingHistory();
        System.out.print("How many books do you want to add to browsing history? ");
        int hCount = sc.nextInt();

        for (int i = 0; i < hCount; i++) {
            System.out.print("Enter Book ID to view: ");
            int viewId = sc.nextInt();
            Book found = findBookById(head, viewId);
            if (found != null) {
                history.addHistory(found);
            } else {
                System.out.println("Book ID not found in catalog!");
            }
        }

        System.out.print("Enter Book ID to remove from history (or -1 to skip): ");
        int removeId = sc.nextInt();
        if (removeId != -1) {
            boolean removed = history.removeHistory(removeId);
            System.out.println("Removed: " + removed);
        }
        history.displayForward();
        history.displayBackward();

        // --- TASK 4: BOOK RETURN DROP-BOX (STACK) ---
        System.out.println("\n--- 4. BOOK RETURN DROP-BOX ---");
        ReturnStack stack = new ReturnStack();
        System.out.print("How many books are being returned to the drop-box? ");
        int rCount = sc.nextInt();

        for (int i = 0; i < rCount; i++) {
            System.out.print("Enter Book ID being returned: ");
            int retId = sc.nextInt();
            Book found = findBookById(head, retId);
            if (found != null) {
                stack.returnBook(found);
            } else {
                System.out.println("Book ID not found in catalog!");
            }
        }
        sc.nextLine(); // Consume leftover newline

        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());
        System.out.println("Processed Return: " + stack.processReturn());
        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());

        // --- TASK 5: RESERVATION WAITLIST (QUEUE) ---
        System.out.println("\n--- 5. RESERVATION WAITLIST ---");
        ReservationQueue queue = new ReservationQueue();
        System.out.print("How many students want to join the waitlist? ");
        int sCount = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= sCount; i++) {
            System.out.print("Enter Student " + i + " Name: ");
            String name = sc.nextLine();
            queue.joinWaitlist(name);
        }

        System.out.println("Allocated book to: " + queue.allocateBook());
        queue.displayWaitlist();

        sc.close();
    }
}
