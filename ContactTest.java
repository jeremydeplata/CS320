package contactservice;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

	@Test //verify contact to create with valid fields 
	void testCreateContact() {
		Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

	        assertEquals("22", contact.getContactID());
	        assertEquals("Clayton", contact.getFirstName());
	        assertEquals("Kershaw", contact.getLastName());
	        assertEquals("1234567890", contact.getPhone());
	        assertEquals("1000 Vin Scully Ave", contact.getAddress());


	}
	@Test // verify contactID doesn't exceed 10 characters
void testInvalidContactID() {
	assertThrows(IllegalArgumentException.class, () ->{
		new Contact("12345678901", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");
		
	});
}
	@Test // verify ID can't be null
	void testNullContactID() {
		assertThrows(IllegalArgumentException.class, () ->{
			new Contact(null, "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");
			});
	}

	@Test // verify first name can't exceed 10 characters
	void testInvalidFirstName() {
		assertThrows(IllegalArgumentException.class, () -> {
			new Contact("22", "ClaytonEdward", "Kershaw", "1234567890", "1000 Vin Scully Ave");
			});
}
	@Test // verify first name can't be null
	void testNullFirstName() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", null, "Kershaw", "1234567890", "1000 Vin Scully Ave");
	        });
	}
	@Test //verify last name can't exceed 10 characters
	void testInvalidLastName() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", "KershawEdward", "1234567890", "1000 Vin Scully Ave");
	        });
	}
	@Test // verify last name can't be null
	void testNullLastName() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", null, "1234567890", "1000 Vin Scully Ave");
	        });
	}
	@Test // verify phone numbers contain exactly 10 numbers
	void testInvalidPhone() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", "Kershaw", "123456789", "1000 Vin Scully Ave");
	        });
	}
	@Test // verify phone number can't exceed 10 digits
	void testPhoneTooLong() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", "Kershaw", "12345678901", "1000 Vin Scully Ave");
	    });
	}
	@Test // verify phone numbers can't be null
	void testNullPhone() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", "Kershaw", null, "1000 Vin Scully Ave");
	        });
	}
	@Test // verify phone numbers only contain digits
	void testPhoneWithLetters() {
	    assertThrows(IllegalArgumentException.class, () -> {
	        new Contact("22", "Clayton", "Kershaw", "123456789A", "1000 Vin Scully Ave");
	        });
	} 
	@Test // verify address can't exceed 30 characters
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Avenue Los Angeles");
            });
    }

    @Test // verify address can't be null
    void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("22", "Clayton", "Kershaw", "1234567890", null);
            });

    }
    @Test // verify first name can be updated
    void testUpdateFirstName() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        contact.setFirstName("Edward");

        assertEquals("Edward", contact.getFirstName());
        }

    @Test // verify last name can be updated
    void testUpdateLastName() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        contact.setLastName("Edward");

        assertEquals("Edward", contact.getLastName());
        }
    @Test // verify phone number can be updated
    void testUpdatePhone() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        contact.setPhone("0987654321");

        assertEquals("0987654321", contact.getPhone());
        }
    @Test // verify address can be updated
    void testUpdateAddress() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        contact.setAddress("Los Angeles");

        assertEquals("Los Angeles", contact.getAddress());
        }
    @Test // verify updated first name doesn't exceed 10 characters
    void testInvalidFirstNameUpdate() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("ClaytonEdward");
        });
        assertEquals("Clayton", contact.getFirstName());
    }
    @Test // verify updated last name doesn't exceed 10 characters
    void testInvalidLastNameUpdate() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("KershawEdward");
            });
        }
    @Test // verify updated phone number only contain 10 digits
    void testInvalidPhoneUpdate() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertThrows(IllegalArgumentException.class, () -> {
        	contact.setPhone("123456789");
            });
        }
    @Test // verify address can't exceed 30 characters
    void testInvalidAddressUpdate() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("1000 Vin Scully Avenue Los Angeles");
            });
        }
    @Test // verify updates can't be null
    void testNullUpdates() {
        Contact contact = new Contact("22", "Clayton", "Kershaw", "1234567890", "1000 Vin Scully Ave");

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        }
    
    @Test // verify fields accept maximum allowed character lengths
    void testMaximumFieldLengths() {
        Contact contact = new Contact("A".repeat(10), "B".repeat(10), "C".repeat(10), "1234567890", "D".repeat(30));

        assertEquals("A".repeat(10), contact.getContactID());
        assertEquals("B".repeat(10), contact.getFirstName());
        assertEquals("C".repeat(10), contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("D".repeat(30), contact.getAddress());
    }
}