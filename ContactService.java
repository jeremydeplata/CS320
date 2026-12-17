package contactservice;
import java.util.HashMap;

public class ContactService {
	private HashMap<String, Contact> contacts = new HashMap<>();
	
	public void addContact(Contact contact) {
		if(contact == null) {
			throw new IllegalArgumentException("Invalid Contact");
		}
		if (contacts.containsKey(contact.getContactID())) {
			throw new IllegalArgumentException("Contact ID already exists");
		}
		contacts.put(contact.getContactID(), contact);
	}
	public void deleteContact(String contactID) {
		if(!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		contacts.remove(contactID);
	}

	public void updateContact(String contactID, String firstName, String lastName, String phone, String address) {
		if (!contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
    }

		Contact contact = contacts.get(contactID);

		contact.setFirstName(firstName);
		contact.setLastName(lastName);
		contact.setPhone(phone);
		contact.setAddress(address);
}

}
