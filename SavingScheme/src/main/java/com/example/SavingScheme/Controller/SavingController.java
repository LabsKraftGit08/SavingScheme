package com.example.SavingScheme.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SavingScheme.Model.Customer;
import com.example.SavingScheme.Service.ChatService;
import com.example.SavingScheme.Service.CustomerService;
import com.example.SavingScheme.Service.FabouriteService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
@RestController
public class SavingController {

  
   
    @Autowired
    private CustomerService customerService;
    @Autowired
    private FabouriteService fabouriteService;
    @Autowired
    private ChatService chatService;
    
    //genarte the endpoing for customer registartion, login, add to favourite, view favourite, remove from favourite, chat with admin
    //integarte with llm for chat with admin
@PostMapping("/registration")
public ResponseEntity<Customer> registerCustomer(@RequestBody Customer customer) {
    //register customer logic with try and catch block
        try {
        
              Customer registeredCustomer = customerService.registerCustomer(customer);
                return ResponseEntity.ok(registeredCustomer); // 200 OK
            
        } catch (Exception e) {
             return ResponseEntity.status(409).body(null);
        }
    
 
    
}
@GetMapping("/login")
public String loginCustomer() {
    return "Customer logged in successfully";
}
@GetMapping("/addToFavourite")
public String addToFavourite() {
    return "Added to favourite successfully";
}
@GetMapping("/viewFavourite")
public String viewFavourite() {
    return "Viewing favourite successfully";
}



}

