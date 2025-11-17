import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LibraryCatalogueSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<CatalogCard> catalogue = new ArrayList<>();

        int choice;
        do {
            System.out.println("\n=== LIBRARY CATALOGUE SYSTEM ===");
            System.out.println("1. Add Catalog Card");
            System.out.println("2. Edit Catalog Card");
            System.out.println("3. Remove Catalog Card");
            System.out.println("4. View Single Catalog Card");
            System.out.println("5. View Entire Catalogue (Sorted)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addCatalogCard(catalogue, scanner);
                    break;
                case 2:
                    editCatalogCard(catalogue, scanner);
                    break;
                case 3:
                    removeCatalogCard(catalogue, scanner);
                    break;
                case 4:
                    viewSingleCatalogCard(catalogue, scanner);
                    break;
                case 5:
                    viewEntireCatalogue(catalogue);
                    break;
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }

    private static void addCatalogCard(List<CatalogCard> catalogue, Scanner scanner) {
        System.out.println("\n--- Add Catalog Card ---");

        System.out.print("Enter Card ID (integer): ");
        int cardID = readInt(scanner);

        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();

        System.out.print("Enter Book Author: ");
        String author = scanner.nextLine();

        System.out.print("Enter Year Published (integer): ");
        int year = readInt(scanner);

        System.out.print("Enter Publisher: ");
        String publisher = scanner.nextLine();

        CatalogCard newCard = new CatalogCard(cardID, title, author, year, publisher);
        catalogue.add(newCard);

        Collections.sort(catalogue);

        System.out.println("Catalog card added successfully and catalogue sorted by Card ID.");
    }

    private static void editCatalogCard(List<CatalogCard> catalogue, Scanner scanner) {
        System.out.println("\n--- Edit Catalog Card ---");
        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty. Nothing to edit.");
            return;
        }

        System.out.print("Enter Card ID of the catalog card to edit: ");
        int cardID = readInt(scanner);

        CatalogCard card = findByCardID(catalogue, cardID);
        if (card == null) {
            System.out.println("No catalog card found with Card ID " + cardID);
            return;
        }

        System.out.println("Current details:");
        System.out.println(card);
        System.out.println("\nEnter new details (leave blank to keep current value).");

        System.out.print("New Book Title (current: " + card.getBookTitle() + "): ");
        String newTitle = scanner.nextLine();
        if (!newTitle.trim().isEmpty()) {
            card.setBookTitle(newTitle.trim());
        }

        System.out.print("New Book Author (current: " + card.getBookAuthor() + "): ");
        String newAuthor = scanner.nextLine();
        if (!newAuthor.trim().isEmpty()) {
            card.setBookAuthor(newAuthor.trim());
        }

        System.out.print("New Year Published (current: " + card.getYearPublished() + ", press Enter to keep): ");
        String yearInput = scanner.nextLine();
        if (!yearInput.trim().isEmpty()) {
            try {
                int newYear = Integer.parseInt(yearInput.trim());
                card.setYearPublished(newYear);
            } catch (NumberFormatException e) {
                System.out.println("Invalid year input. Keeping old value.");
            }
        }

        System.out.print("New Publisher (current: " + card.getPublisher() + "): ");
        String newPublisher = scanner.nextLine();
        if (!newPublisher.trim().isEmpty()) {
            card.setPublisher(newPublisher.trim());
        }

        System.out.print("New Card ID (current: " + card.getCardID() + ", press Enter to keep): ");
        String idInput = scanner.nextLine();
        if (!idInput.trim().isEmpty()) {
            try {
                int newID = Integer.parseInt(idInput.trim());
                card.setCardID(newID);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Card ID input. Keeping old value.");
            }
        }

        Collections.sort(catalogue);

        System.out.println("Catalog card updated and catalogue resorted.");
    }

    private static void removeCatalogCard(List<CatalogCard> catalogue, Scanner scanner) {
        System.out.println("\n--- Remove Catalog Card ---");
        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty. Nothing to remove.");
            return;
        }

        System.out.print("Enter Card ID of the catalog card to remove: ");
        int cardID = readInt(scanner);

        CatalogCard card = findByCardID(catalogue, cardID);
        if (card == null) {
            System.out.println("No catalog card found with Card ID " + cardID);
            return;
        }

        catalogue.remove(card);
        System.out.println("Catalog card with Card ID " + cardID + " removed successfully.");
    }

    private static void viewSingleCatalogCard(List<CatalogCard> catalogue, Scanner scanner) {
        System.out.println("\n--- View Single Catalog Card ---");
        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty.");
            return;
        }

        System.out.print("Enter Card ID of the catalog card to view: ");
        int cardID = readInt(scanner);

        CatalogCard card = findByCardID(catalogue, cardID);
        if (card == null) {
            System.out.println("No catalog card found with Card ID " + cardID);
            return;
        }

        System.out.println("\nCatalog Card Details:");
        System.out.println(card);
    }

    private static void viewEntireCatalogue(List<CatalogCard> catalogue) {
        System.out.println("\n--- View Entire Catalogue (Sorted by Card ID) ---");
        if (catalogue.isEmpty()) {
            System.out.println("Catalogue is empty.");
            return;
        }

        Collections.sort(catalogue);

        for (CatalogCard card : catalogue) {
            System.out.println("------------------------------");
            System.out.println(card);
        }
        System.out.println("------------------------------");
        System.out.println("Total cards: " + catalogue.size());
    }

    private static CatalogCard findByCardID(List<CatalogCard> catalogue, int cardID) {
        for (CatalogCard card : catalogue) {
            if (card.getCardID() == cardID) {
                return card;
            }
        }
        return null;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}