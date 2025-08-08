import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("1. Write a new note");
            System.out.println("2. Read all notes");
            System.out.println("3. Exit");
            System.out.print("Choose an option (1, 2, or 3): ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                writeNotes(input);
            } else if (choice == 2) {
                readNotes();
            } else if (choice == 3) {
                System.out.println("OOPS! you have  exited from the Notes App");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 3);

        input.close();
    }
    public static void writeNotes(Scanner input) {
        System.out.print("Enter your note: ");
        String note = input.nextLine();

        try {
            FileWriter writer = new FileWriter("notes.txt", true);
            writer.write(note + "\n");
            writer.close();
            System.out.println("Notes saved successfully!");
        } catch (IOException e) {
            System.out.println("Error occurred while saving the note.");
        }
    }

    public static void readNotes() {
        System.out.println("\nYour Saved Notes:");

        try {
            FileReader fileReader = new FileReader("notes.txt");
            BufferedReader reader = new BufferedReader(fileReader);

            String line = reader.readLine();
            if (line == null) {
                System.out.println("No notes found.");
            }
            while (line != null) {
                System.out.println("- " + line);
                line = reader.readLine();
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("No notes found....");
        }
    }
}
