import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact> contacts = new HashMap<>(); 
 
        // Step 4: add contacts here 
        contacts.put("Ada Lovelace", new Contact("Ada Lovelace", "+1 617 555 0101")); 
        contacts.put("George Washington", new Contact("George Washington", "+1 932 555 0001"));
        contacts.put("Albert Einstein", new Contact("Albert Einstein", "+1 932 555 0002"));
        contacts.put("Isaac Newton", new Contact("Isaac Newton", "+1 932 555 0003"));
        contacts.put("Donald Trump", new Contact("Donald Trump", "+1 932 555 0004"));
        contacts.put("Barack Obama", new Contact("Barack Obama", "+1 932 555 0005"));

        // Step 5: look up a contact 
        Contact contact = contacts.get("Wilbur Wright");
        if (contact != null) {
            System.out.println(contact);
        } else {
            System.out.println("Contact not found");
        }

        // Step 6: print sorted list 
        ArrayList<Contact> contactList = new ArrayList<>(contacts.values());
        Collections.sort(contactList, new Comparator<Contact>() {
            @Override
            public int compare(Contact c1, Contact c2) {
                return c1.getName().compareTo(c2.getName());
            }
        });

        System.out.println("=== All Contacts ===");
        for (Contact c : contactList) {
            System.out.println(c);
        }

    } 
}