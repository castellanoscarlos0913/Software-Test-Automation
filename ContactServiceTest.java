import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("ID100", "Jane", "Doe", "5551234567", "123 Main St");
        service.addContact(contact);
    }

    @Test
    void testAddContactSuccess() {
        Contact newContact = new Contact("ID200", "John", "Smith", "5559876543", "456 Oak Ave");
        service.addContact(newContact);
        Contact retrieved = service.getContact("ID200");
        assertEquals("ID200", retrieved.getContactId());
        assertEquals("John", retrieved.getFirstName());
        assertEquals("Smith", retrieved.getLastName());
        assertEquals("5559876543", retrieved.getPhone());
        assertEquals("456 Oak Ave", retrieved.getAddress());
    }

    @Test
    void testAddNullContactFails() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
        assertEquals("Contact cannot be null", ex.getMessage());
    }

    @Test
    void testAddDuplicateContactIdFailsAndPreservesOriginal() {
        Contact duplicate = new Contact("ID100", "Other", "Person", "5550000000", "999 Elm St");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicate);
        });
        assertEquals("Contact ID already exists", ex.getMessage());
        assertEquals("Jane", service.getContact("ID100").getFirstName());
    }

    @Test
    void testGetContactReturnsDefensiveCopy() {
        Contact retrieved = service.getContact("ID100");
        retrieved.setFirstName("Modified");
        assertEquals("Jane", service.getContact("ID100").getFirstName());
    }

    @Test
    void testGetContactWithNullIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact(null));
    }

    @Test
    void testGetContactWithMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact("BAD_ID"));
    }

    @Test
    void testDeleteContactSuccess() {
        service.deleteContact("ID100");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("ID100"));
    }

    @Test
    void testDeleteNullContactIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void testDeleteMissingContactIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("BAD_ID"));
    }

    @Test
    void testUpdateFirstNameSuccess() {
        service.updateFirstName("ID100", "Alexandria");
        assertEquals("Alexandria", service.getContact("ID100").getFirstName());
    }

    @Test
    void testUpdateFirstNameMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("BAD_ID", "Alice"));
    }

    @Test
    void testUpdateFirstNameNullIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "Alice"));
    }

    @Test
    void testUpdateFirstNameInvalidValueLeavesUnchanged() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("ID100", "Christopher"));
        assertEquals("Jane", service.getContact("ID100").getFirstName());
    }

    @Test
    void testUpdateLastNameSuccess() {
        service.updateLastName("ID100", "Montgomery");
        assertEquals("Montgomery", service.getContact("ID100").getLastName());
    }

    @Test
    void testUpdateLastNameMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("BAD_ID", "Smith"));
    }

    @Test
    void testUpdateLastNameNullIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Smith"));
    }

    @Test
    void testUpdateLastNameInvalidValueLeavesUnchanged() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("ID100", "Bartholomew"));
        assertEquals("Doe", service.getContact("ID100").getLastName());
    }

    @Test
    void testUpdatePhoneSuccess() {
        service.updatePhone("ID100", "5559876543");
        assertEquals("5559876543", service.getContact("ID100").getPhone());
    }

    @Test
    void testUpdatePhoneMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("BAD_ID", "5559876543"));
    }

    @Test
    void testUpdatePhoneNullIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(null, "5559876543"));
    }

    @Test
    void testUpdatePhoneInvalidValueLeavesUnchanged() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID100", "12345"));
        assertEquals("5551234567", service.getContact("ID100").getPhone());
    }

    @Test
    void testUpdateAddressSuccess() {
        service.updateAddress("ID100", "12345 North Main Street Apt 4B");
        assertEquals("12345 North Main Street Apt 4B", service.getContact("ID100").getAddress());
    }

    @Test
    void testUpdateAddressMissingIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("BAD_ID", "456 Oak Ave"));
    }

    @Test
    void testUpdateAddressNullIdFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "456 Oak Ave"));
    }

    @Test
    void testUpdateAddressInvalidValueLeavesUnchanged() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("ID100", "12345 North Main Street Apt 40B"));
        assertEquals("123 Main St", service.getContact("ID100").getAddress());
    }
}