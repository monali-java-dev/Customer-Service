package com.aadiandjava.rest;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.aadiandjava.Customer;
import com.aadiandjava.OrderClient;

@RestController
public class CustomerRestController {
	@Autowired
	OrderClient orderClient;
	@GetMapping("/customer/{id}")
	public ResponseEntity<Map<String, Object>> getCustomerById(@PathVariable Integer id)
	{
		Map<String,Object> customer = new HashMap<String, Object>();
		Map<String, Object> order = orderClient.getOrder(id);
		customer.put("Id",101);
		customer.put("name","Mona");
		customer.put("Address","Pune");
		customer.put("mobileNo",9511584);
		customer.put("Email","monalipalve33@gmail.com");
		customer.put("Order", order);
		return new ResponseEntity<Map<String,Object>>(customer,HttpStatus.OK);
	}
	@GetMapping("/customer2/{id}")
	public ResponseEntity<Customer> getCustomerById2(@PathVariable Integer id)
	{
//		Map<String,Object> customer = new HashMap<String, Object>();
//		customer.put("Id",101);
//		customer.put("name","Mona");
//		customer.put("Address","Pune");
//		customer.put("mobileNo",9511584);
//		customer.put("Email","monalipalve33@gmail.com");
		Customer customer = new Customer(id,"Aakash",95112984,"aakash@gmail.com","pune");
		return new ResponseEntity<Customer>(customer,HttpStatus.OK);
	}

}
