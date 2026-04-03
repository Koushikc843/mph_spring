package com.mphasis.springwebapp.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.mphasis.springwebapp.model.Contact1;
import com.mphasis.springwebapp.service.ContactService;
//
//@Controller
@EnableWebMvc
@RestController
@RequestMapping("/api/v1/contacts")
public class ContactRestController {

    @Autowired
    private ContactService ps;
    
    
    
    @GetMapping
	public ResponseEntity<List<Contact1>> getProducts(){
		return ResponseEntity.ok(ps.getAllContacts1());
	}
    @GetMapping("/{id}")

	public ResponseEntity<Contact1> getProducts(@PathVariable("id") String id){
	return new ResponseEntity<Contact1>(ps.getContact(id),HttpStatus.OK);
		
	}
@PostMapping
 public ResponseEntity<List<Contact1>> addProduct(@RequestBody Contact1 p){
	List<Contact1> saveProduct=ps.addContact(p);
	return new ResponseEntity<> (saveProduct,HttpStatus.CREATED);
}
@DeleteMapping("/{id}")
public ResponseEntity<Contact1> delProduct(@PathVariable("id") String id){
	return new ResponseEntity<Contact1>(ps.delContact(id),HttpStatus.OK);
}
}
//
//    // Show contacts page
//    @RequestMapping(value = "/contacts", method = RequestMethod.GET)
//    public String contactsPage(Model model) {
//        List<Contact1> contacts = contactService.getAllContacts();
//        model.addAttribute("contacts", contacts);
//        return "contactspage";
//    }
//
//    // Handle form submission
//    @RequestMapping(value = "/contacts/add", method = RequestMethod.POST)
//    public String addContact(Contact1 contact, Model model) {
//        contactService.saveContact(contact);   // insert into DB
//        List<Contact1> contacts = contactService.getAllContacts(); // reload updated list
//        model.addAttribute("contacts", contacts);
//        return "contactspage"; // return same view with updated table
//    }

