import java.util.Scanner;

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
}

public class LibraryManagement {

    // TASK 1:
    public static int removeDuplicates(Book[] books, int n) {
        if (n == 0)
            return 0;

        int unique = 1;
        for (int i = 1; i < n; i++) {
            if (books[i].bookId != books[unique - 1].bookId) {
                books[unique] = books[i];
                unique++;
            }
        }
        return unique;
    }

    // TASK 2:
    public static void searchByTitle(Book[] books, int count, String query) {
        boolean found = false;
        String lowerQuery = query.toLowerCase();

        for (int i = 0; i < count; i++) {
            if (books[i].title.toLowerCase().contains(lowerQuery)) {
                System.out.println("[" + books[i].bookId + "] " + books[i].title + " - Rs. " + books[i].price);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No book found matching that title.");
        }
    }

    // TASK 3:
    public static void sortByPrice(Book[] books, int count) {
        int swaps = 0;
        for (int i = 0; i < count - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < count; j++) {
                if (books[j].price < books[minIdx].price) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Book temp = books[i];
                books[i] = books[minIdx];
                books[minIdx] = temp;
                swaps++;
            }
        }
        System.out.println("Total Swaps performed: " + swaps);
    }

    // TASK 4:
    public static int searchByPrice(Book[] books, int count, double targetPrice) {
        int left = 0;
        int right = count - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (books[mid].price == targetPrice) {
                return mid;
            }
            if (books[mid].price < targetPrice) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    // TASK 5:
    public static int minBooksForTargetCost(Book[] books, int count, double targetCost) {
        int left = 0;
        double currentSum = 0;
        int minLength = count + 1;

        for (int right = 0; right < count; right++) {
            currentSum += books[right].price;

            while (currentSum >= targetCost) {
                minLength = Math.min(minLength, right - left + 1);
                currentSum -= books[left].price;
                left++;
            }
        }
        return (minLength == count + 1) ? 0 : minLength;
    }

    // MAIN METHOD USING SCANNER
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take initial array limit from user
        System.out.print("Enter total number of books to scan: ");
        int n = sc.nextInt();
        sc.nextLine();
        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Entering Details for Book " + (i + 1) + " ---");
            System.out.print("Book ID (integer): ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price (Rs.): ");
            double price = sc.nextDouble();
            sc.nextLine();

            books[i] = new Book(id, title, author, price);
        }

        // Execute Task 1
        System.out.println("\n=== Task 1: Cleaning Up Duplicates ===");
        int count = removeDuplicates(books, n);
        System.out.println("Unique Books remaining in catalog: " + count);

        // Execute Task 2
        System.out.println("\n=== Task 2: Partial Title Search ===");
        System.out.print("Enter word to search by title: ");
        String searchTitle = sc.nextLine();
        System.out.println("Search Results:");
        searchByTitle(books, count, searchTitle);

        // Execute Task 3
        System.out.println("\n=== Task 3: Sorting Catalog by Price ===");
        sortByPrice(books, count);
        System.out.println("Books ordered from cheapest to priciest:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". [" + books[i].bookId + "] " + books[i].title + " - Rs. " + books[i].price);
        }

        // Execute Task 4
        System.out.println("\n=== Task 4: Exact Price Verification ===");
        System.out.print("Enter exact book price to find: ");
        double searchPrice = sc.nextDouble();
        int priceIdx = searchByPrice(books, count, searchPrice);
        if (priceIdx != -1) {
            System.out.println("Book found at sorted index " + priceIdx + ": " + books[priceIdx].title);
        } else {
            System.out.println("No matching book found with that price tag.");
        }

        // Execute Task 5
        System.out.println("\n=== Task 5: Minimum Consecutive Books for Cost Ceiling ===");
        System.out.print("Enter target grant cost (S): ");
        double targetCost = sc.nextDouble();
        int minConsecutive = minBooksForTargetCost(books, count, targetCost);
        if (minConsecutive == 0) {
            System.out.println("No combination of continuous books can reach Rs. " + targetCost);
        } else {
            System.out.println("Minimum consecutive books needed to hit target: " + minConsecutive);
        }

        sc.close();
    }
}