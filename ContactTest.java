import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.Test;

public class ContactTest {

    // Exact max valid boundaries: ID=10, firstName=10, lastName=10, phone=10 digits, address=30
    @Test
    void testContactCreationSuccessAtMaxBoundaries() {
        Contact contact = new Contact(
            "1234567890",
            "Alexandria",
            "Montgomery",
            "5551234567",
            "12345 North Main Street Apt 4B"
        );
        assertEquals("1234567890", contact.getContactId());
        assertEquals("Alexandria", contact.getFirstName());
        assertEquals("Montgomery", contact.getLastName());
        assertEquals("5551234567", contact.getPhone());
        assertEquals("12345 North Main Street Apt 4B", contact.getAddress());
    }

    @Test
    void testContactIdIsNotUpdatable() throws NoSuchFieldException {
        Field idField = Contact.class.getDeclaredField("contactId");
        assertTrue(Modifier.isFinal(idField.getModifiers()));
        assertThrows(NoSuchMethodException.class, () -> {
            Contact.class.getDeclaredMethod("setContactId", String.class);
        });

        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        contact.setFirstName("John");
        contact.setLastName("Smith");
        contact.setPhone("5559876543");
        contact.setAddress("456 Oak Ave");
        assertEquals("12345", contact.getContactId());
    }

    @Test
    void testNullContactIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Jane", "Doe", "5551234567", "123 Main St");
        });
    }

    @Test
    void testContactIdTooLongThrows() {
        // 11 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Jane", "Doe", "5551234567", "123 Main St");
        });
    }

    @Test
    void testNullFirstNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Doe", "5551234567", "123 Main St");
        });
    }

    @Test
    void testFirstNameTooLongThrows() {
        // 11 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Christopher", "Doe", "5551234567", "123 Main St");
        });
    }

    @Test
    void testNullLastNameThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", null, "5551234567", "123 Main St");
        });
    }

    @Test
    void testLastNameTooLongThrows() {
        // 11 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Bartholomew", "5551234567", "123 Main St");
        });
    }

    @Test
    void testNullPhoneThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", null, "123 Main St");
        });
    }

    @Test
    void testPhoneTooShortThrows() {
        // 9 digits
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", "555123456", "123 Main St");
        });
    }

    @Test
    void testPhoneTooLongThrows() {
        // 11 digits
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", "55512345678", "123 Main St");
        });
    }

    @Test
    void testPhoneNonDigitsThrows() {
        // 10 characters with non-digit
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", "555123456A", "123 Main St");
        });
    }

    @Test
    void testNullAddressThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", "5551234567", null);
        });
    }

    @Test
    void testAddressTooLongThrows() {
        // 31 characters
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jane", "Doe", "5551234567", "12345 North Main Street Apt 40B");
        });
    }

    @Test
    void testSetFirstNameValid() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        contact.setFirstName("Alexandria");
        assertEquals("Alexandria", contact.getFirstName());
    }

    @Test
    void testSetFirstNameNullLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    void testSetFirstNameTooLongLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("Christopher"));
        assertEquals("Jane", contact.getFirstName());
    }

    @Test
    void testSetLastNameValid() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        contact.setLastName("Montgomery");
        assertEquals("Montgomery", contact.getLastName());
    }

    @Test
    void testSetLastNameNullLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertEquals("Doe", contact.getLastName());
    }

    @Test
    void testSetLastNameTooLongLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("Bartholomew"));
        assertEquals("Doe", contact.getLastName());
    }

    @Test
    void testSetPhoneValid() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        contact.setPhone("5559876543");
        assertEquals("5559876543", contact.getPhone());
    }

    @Test
    void testSetPhoneNullLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    void testSetPhoneInvalidLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("555123456A"));
        assertEquals("5551234567", contact.getPhone());
    }

    @Test
    void testSetAddressValid() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        contact.setAddress("12345 North Main Street Apt 4B");
        assertEquals("12345 North Main Street Apt 4B", contact.getAddress());
    }

    @Test
    void testSetAddressNullLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    void testSetAddressTooLongLeavesUnchanged() {
        Contact contact = new Contact("12345", "Jane", "Doe", "5551234567", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("12345 North Main Street Apt 40B"));
        assertEquals("123 Main St", contact.getAddress());
    }
}