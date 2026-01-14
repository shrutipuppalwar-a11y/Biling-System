package org.example.biling.controller;

import org.example.biling.exception.ResourceNotFound;
import org.example.biling.model.Customer;
import org.example.biling.service.CustomerServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
   private final CustomerServiceImpl service;
   public CustomerController(CustomerServiceImpl customerService){
       this.service=customerService;
   }

    @PostMapping
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer){
        try {
            return new ResponseEntity<>(service.addCustomer(new Customer(customer.getAddress(), customer.getEmail(), customer.getPhone(),customer.getName() )), HttpStatus.OK);
        }catch (ResourceNotFound e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<Customer> updateById(@PathVariable int id, @RequestBody Customer c){
        try {
            return ResponseEntity.ok(service.updateCustomer(id,c));
        }catch (ResourceNotFound e){
            return ResponseEntity.notFound().build();
        }
    }
//   @GetMapping



    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable long id){
        try {
            return new ResponseEntity<>(service.getCustomerBYId(id), HttpStatus.OK);
        }catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @RequestMapping(method = RequestMethod.GET)
//  @GetMapping -> @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<List<Customer>>getAllCustomer(){
        try {
            return new ResponseEntity<>(service.getAllCustomer(), HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }





}




