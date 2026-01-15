package com.springPackage.Controller;
import com.springPackage.Model.Contact;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class ContactController {

    // temporary memory (database)
    private List<Contact> contacts = new ArrayList<>();

    // POST API → contact add
    @PostMapping("/contacts")
    public Contact addContact(@RequestBody Contact contact) {
        contacts.add(contact);
        return contact;
    }

    // GET API → all contacts
    @GetMapping("/contacts")
    public List<Contact> getContacts() {
        return contacts;
    }
    
 // DELETE API → contact delete by phone
    @DeleteMapping("/contacts/{phone}")
    public String deleteContact(@PathVariable String phone) {
    	
//    	contacts.removeIf(c -> c.getPhone().equals(phone));        // 1st method to delete and removeIf = for-loop + if + remove (shortcut)
//        return "Deleted";

        for (Contact c : contacts) {                         // 2nd method to delete
            if (c.getPhone().equals(phone)) {
                contacts.remove(c);
                return "Deleted";
            }
        }
        return "Not found";
    }
    
}

