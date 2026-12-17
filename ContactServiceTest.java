
package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactServiceTest {

    @Test // verify contact can be added
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertDoesNotThrow(() -> service.addContact(contact));
    }
    @Test // verify contact IDs must be unique
    void testDuplicateContactID() {
        ContactService service = new ContactService();

        Contact contact1 = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");
        Contact contact2 = new Contact("22", "Edward", "Kershaw", "0987654321", "Los Angeles");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }
    @Test // verify null contacts can't be added
    void testNullContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(null);
        });
    }
    @Test // verify contact can be deleted by ID
    void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        service.addContact(contact);
        service.deleteContact("22");

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("22");
        });
    }
    @Test // verify nonexistent contact can't be deleted
    void testDeleteInvalidContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("99");
        });
    }
    @Test // verify contact fields can be updated by ID
    void testUpdateContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        service.addContact(contact);
        service.updateContact("22", "Edward", "Puig", "0987654321", "Los Angeles");

        assertEquals("Edward", contact.getFirstName());
        assertEquals("Puig", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("Los Angeles", contact.getAddress());
        assertEquals("22", contact.getContactID());
    }
    @Test // verify nonexistent contact can't be updated
    void testUpdateInvalidContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("99", "Edward", "Kershaw", "0987654321", "Los Angeles");
        });
    }
    @Test // verify updated phone number must contain exactly 10 digits
    void testUpdateInvalidPhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("22", "Clayton", "Kershaw", "12345", "1000 Vin Scully Ave");
        });
    }
    @Test // verify updated address can't exceed 30 characters
    void testUpdateInvalidAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        service.addContact(contact);

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Avenue Los Angeles");
        });
    }
}