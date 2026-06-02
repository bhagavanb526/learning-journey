import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String JSON_FILE = "contacts.json";

    public static void saveContacts(List<Contact> contacts) {

        try (Writer writer = new FileWriter(JSON_FILE)) {

            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(contacts, writer);

            System.out.println("Contacts saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

    public static List<Contact> loadContacts() {

        try (Reader reader = new FileReader(JSON_FILE)) {

            Gson gson = new Gson();

            Type type = new TypeToken<List<Contact>>() {
            }.getType();

            List<Contact> contacts = gson.fromJson(reader, type);

            return contacts != null ? contacts : new ArrayList<>();

        } catch (FileNotFoundException e) {

            System.out.println("No existing contact file found.");
            return new ArrayList<>();

        } catch (IOException e) {

            System.out.println("Error loading contacts.");
            return new ArrayList<>();
        }
    }

    public static void exportToCSV(List<Contact> contacts) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("contacts.csv"))) {

            writer.write("Name,Phone,Email");
            writer.newLine();

            for (Contact contact : contacts) {

                writer.write(contact.getName() + "," +
                        contact.getPhone() + "," +
                        contact.getEmail());

                writer.newLine();
            }

            System.out.println("CSV exported successfully.");

        } catch (IOException e) {
            System.out.println("Error exporting CSV: " + e.getMessage());
        }
    }
}