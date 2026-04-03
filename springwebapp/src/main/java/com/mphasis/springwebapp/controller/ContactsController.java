package com.mphasis.springwebapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.mphasis.springwebapp.model.Contact1;
import com.mphasis.springwebapp.service.ContactService;

@Controller
public class ContactsController {

    @Autowired
    private ContactService contactService;

    // Show contacts page
    @RequestMapping(value = "/contacts", method = RequestMethod.GET)
    public String contactsPage(Model model) {
        List<Contact1> contacts = contactService.getAllContacts();
        model.addAttribute("contacts", contacts);
        return "contactspage";
    }

    // Handle form submission
    @RequestMapping(value = "/contacts/add", method = RequestMethod.POST)
    public String addContact(Contact1 contact, Model model) {
        contactService.saveContact(contact);   // insert into DB
        List<Contact1> contacts = contactService.getAllContacts(); // reload updated list
        model.addAttribute("contacts", contacts);
        return "contactspage"; // return same view with updated table
    }
}
