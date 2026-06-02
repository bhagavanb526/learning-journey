import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ContactManager manager =
                new ContactManager();

        while (true) {

            System.out.println("\n===== CONTACT MANAGER =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Export CSV");
            System.out.println("6. Exit");

            System.out.print("Choose Option: ");

            try {

                int choice =
                        Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Name: ");
                        String name =
                                scanner.nextLine();

                        System.out.print("Phone: ");
                        String phone =
                                scanner.nextLine();

                        System.out.print("Email: ");
                        String email =
                                scanner.nextLine();

                        manager.addContact(
                                new Contact(
                                        name,
                                        phone,
                                        email));

                        System.out.println(
                                "Contact Added.");

                        break;

                    case 2:

                        manager.displayContacts();

                        break;

                    case 3:

                        System.out.print(
                                "Enter Contact Name: ");

                        String editName =
                                scanner.nextLine();

                        System.out.print(
                                "New Phone: ");

                        String newPhone =
                                scanner.nextLine();

                        System.out.print(
                                "New Email: ");

                        String newEmail =
                                scanner.nextLine();

                        manager.editContact(
                                editName,
                                newPhone,
                                newEmail);

                        break;

                    case 4:

                        System.out.print(
                                "Enter Contact Name: ");

                        String deleteName =
                                scanner.nextLine();

                        manager.deleteContact(
                                deleteName);

                        break;

                    case 5:

                        manager.exportContacts();

                        break;

                    case 6:

                        System.out.println(
                                "Exiting Program...");

                        scanner.close();
                        return;

                    default:

                        System.out.println(
                                "Invalid Choice.");
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");

            } catch (ContactNotFoundException e) {

                System.out.println(
                        e.getMessage());

            } catch (Exception e) {

                System.out.println(
                        "Unexpected Error: "
                                + e.getMessage());
            }
        }
    }
}