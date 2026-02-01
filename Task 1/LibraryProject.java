import java.io.*;
import java.util.*;

class Book {
    int id;
    String title;
    String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toFileString() {
        return id + "," + title + "," + author;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class LibraryProject {
    private static final String FILE_NAME = "library_data.txt";
    private static List<Book> bookList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadDataFromFile(); // Program start avvagane file nundi data load chestundi

        while (true) {
            System.out.println("\n--- Library CLI Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1": addBook(); break;
                case "2": removeBook(); break;
                case "3": searchBook(); break;
                case "4": displayBooks(); break;
                case "5":
                    saveDataToFile();
                    System.out.println("Data saved. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid input! Please enter a number between 1-5.");
            }
        }
    }
    // 1. ADD BOOK
    private static void addBook() {
        try {
            System.out.print("Enter Book ID (Integer only): ");
            int id = Integer.parseInt(sc.nextLine());

            // Check if ID already exists
            for (Book b : bookList) {
                if (b.id == id) {
                    System.out.println("Error: A book with this ID already exists.");
                    return;
                }
            }

            System.out.print("Enter Book Title: ");
            String title = sc.nextLine().trim();
            if (title.isEmpty()) throw new Exception("Title cannot be empty!");

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine().trim();
            if (author.isEmpty()) throw new Exception("Author cannot be empty!");

            bookList.add(new Book(id, title, author));
            System.out.println("Book added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Error: ID must be a valid number.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. REMOVE BOOK
    private static void removeBook() {
        try {
            System.out.print("Enter Book ID to remove: ");
            int id = Integer.parseInt(sc.nextLine());
            boolean removed = bookList.removeIf(b -> b.id == id);

            if (removed) {
                System.out.println("Book removed successfully.");
            } else {
                System.out.println("Error: No book found with ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid numerical ID.");
        }
    }

    // 3. SEARCH BOOK
    private static void searchBook() {
        System.out.print("Enter Title to search: ");
        String query = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Book b : bookList) {
            if (b.title.toLowerCase().contains(query)) {
                System.out.println("Found: " + b);
                found = true;
            }
        }
        if (!found) System.out.println("No books found with that title.");
    }

    // 4. DISPLAY ALL
    private static void displayBooks() {
        if (bookList.isEmpty()) {
            System.out.println("The library is empty.");
        } else {
            System.out.println("\n--- Current Library Collection ---");
            for (Book b : bookList) System.out.println(b);
        }
    }

    // 5. FILE HANDLING - SAVE
    private static void saveDataToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Book b : bookList) {
                writer.println(b.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file.");
        }
    }

    // 6. FILE HANDLING - LOAD
    private static void loadDataFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    bookList.add(new Book(Integer.parseInt(parts[0]), parts[1], parts[2]));
                }
            }
        } catch (Exception e) {
            System.out.println("Starting with a fresh library (no previous data found).");
        }
    }
}
