import java.util.ArrayList;
import java.util.List;

public class ContactManager {

    private List<Contact> contacts;

    public ContactManager() {
        contacts = FileHandler.loadContacts();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
        FileHandler.saveContacts(contacts);
    }

    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }

    public void deleteContact(String name)
            throws ContactNotFoundException {

        Contact contact = findContact(name);

        contacts.remove(contact);

        FileHandler.saveContacts(contacts);

        System.out.println("Contact deleted successfully.");
    }

    public void editContact(String name,
                            String newPhone,
                            String newEmail)
            throws ContactNotFoundException {

        Contact contact = findContact(name);

        contact.setPhone(newPhone);
        contact.setEmail(newEmail);

        FileHandler.saveContacts(contacts);

        System.out.println("Contact updated successfully.");
    }

    private Contact findContact(String name)
            throws ContactNotFoundException {

        for (Contact contact : contacts) {

            if (contact.getName()
                    .equalsIgnoreCase(name)) {
                return contact;
            }
        }

        throw new ContactNotFoundException(
                "Contact not found: " + name);
    }

    public void exportContacts() {
        FileHandler.exportToCSV(contacts);
    }
}