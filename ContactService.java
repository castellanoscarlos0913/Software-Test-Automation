// This class manages contact objects in memory, supporting unique additions, deletions, and updates by ID.
import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a contact with a unique ID
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact per contact ID
    public void deleteContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        contacts.remove(contactId);
    }

    // Update first name per contact ID
    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    // Update last name per contact ID
    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    // Update phone number per contact ID
    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    // Update address per contact ID
    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    // Return a defensive copy of the stored contact
    public Contact getContact(String contactId) {
        Contact contact = findContact(contactId);
        return new Contact(
            contact.getContactId(),
            contact.getFirstName(),
            contact.getLastName(),
            contact.getPhone(),
            contact.getAddress()
        );
    }

    // Internal lookup helper shared by updates and getContact
    private Contact findContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        return contact;
    }
}