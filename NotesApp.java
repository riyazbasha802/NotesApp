import java.io.*;
import java.util.Scanner;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt"; // File to store notes

    // Method to write notes to the file (append = true for adding, false for overwriting)
    public static void writeNote(String note, boolean append) {
        try (FileWriter writer = new FileWriter(FILE_NAME, append)) {
            writer.write(note + System.lineSeparator());
            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing note: " + e.getMessage());
        }
    }

    // Method to read all saved notes from the file
    public static void readNotes() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("----- Your Notes -----");
            while ((line = reader.readLine()) != null) {
                System.out.println("- " + line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No notes found. The file doesn't exist yet.");
        } catch (IOException e) {
            System.out.println("Error reading notes: " + e.getMessage());
        }
    }

    // Main method with a simple interactive menu
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n== Notes App ==");
            System.out.println("1. Add Note");
            System.out.println("2. Show Notes");
            System.out.println("3. Overwrite Notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String newNote = scanner.nextLine();
                    writeNote(newNote, true); // append = true
                    break;
                case 2:
                    readNotes();
                    break;
                case 3:
                    System.out.println("This will overwrite all existing notes!");
                    System.out.print("Are you sure? (yes/no): ");
                    String confirm = scanner.nextLine().trim().toLowerCase();
                    if (confirm.equals("yes")) {
                        System.out.print("Enter your new note: ");
                        String overwriteNote = scanner.nextLine();
                        writeNote(overwriteNote, false); // append = false
                    } else {
                        System.out.println("Operation cancelled.");
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }
}
