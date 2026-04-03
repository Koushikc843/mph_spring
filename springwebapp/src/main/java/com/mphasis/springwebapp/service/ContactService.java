package com.mphasis.springwebapp.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.mphasis.springwebapp.dao.ContactDAO;
import com.mphasis.springwebapp.model.Contact1;

@Service
public class ContactService {
	@Autowired
	private ContactDAO contactDAO;

	@Transactional(propagation = Propagation.REQUIRED)
public int createContact(Contact1 contact1) {
		return contactDAO.save(contact1);
}
	
	public List<Contact1> getAllContacts(){
		return contactDAO.findAll();
	}
    public void saveContact(Contact1 contact) {
        contactDAO.save(contact);
    }
    

	public List<Contact1> getAllContacts1() {
		return contactDAO.findAll();
	}
	public Contact1 getContact(String id){
		return contactDAO.findAll().stream().filter(p->p.getId().equals(id)).findFirst().get();
		
	}
	
	
	public List<Contact1> addContact(Contact1 p) {
		contactDAO.findAll().add(p);
		return contactDAO.findAll();
	}
	public Contact1 delContact(String id) {
		Contact1 p=getContact(id);
		if(contactDAO.findAll().remove(p))
			return p;
		else
			return null;
	}


}
	
	
	
//	public List<Contact1> addContact(Contact1 p) {
//		products.add(p);
//		return products;
//	}
//	public Contact1 delContact(String id) {
//		Contact1 p=getProduct(id);
//		if(products.remove(p))
//			return p;
//		else
//			return null;
//	}

