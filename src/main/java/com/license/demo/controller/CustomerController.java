package com.license.demo.controller;

import com.license.demo.dto.CustomerDto;
import com.license.demo.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ResponseEntity<CustomerDto> createCustomer(@Valid @RequestBody CustomerDto customerDto) {
        try {
            CustomerDto createdCustomer = customerService.createCustomer(customerDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCustomer);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    @GetMapping("online")
    public ResponseEntity<?> checkOnline(){
        CustomerDto fakeData = new CustomerDto();

        return ResponseEntity.ok(fakeData);
    }
    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerDto> updateCustomer(@PathVariable String customerId,
                                                      @Valid @RequestBody CustomerDto customerDto) {
        try {
            CustomerDto updatedCustomer = customerService.updateCustomer(customerId, customerDto);
            return ResponseEntity.ok(updatedCustomer);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerDto> getCustomerById(@PathVariable String customerId) {
        try {
            CustomerDto customer = customerService.getCustomerById(customerId);
            return ResponseEntity.ok(customer);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<CustomerDto>> getAllCustomers() {
        List<CustomerDto> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/active")
    public ResponseEntity<List<CustomerDto>> getActiveCustomers() {
        List<CustomerDto> customers = customerService.getActiveCustomers();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/search")
    public ResponseEntity<List<CustomerDto>> searchCustomers(@RequestParam String term) {
        List<CustomerDto> customers = customerService.searchCustomers(term);
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/search/email")
    public ResponseEntity<List<CustomerDto>> searchCustomersByEmail(@RequestParam String email) {
        List<CustomerDto> customers = customerService.searchCustomersByEmail(email);
        return ResponseEntity.ok(customers);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String customerId) {
        try {
            customerService.deleteCustomer(customerId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{customerId}/deactivate")
    public ResponseEntity<Void> deactivateCustomer(@PathVariable String customerId) {
        try {
            customerService.deactivateCustomer(customerId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/count/active")
    public ResponseEntity<Long> getActiveCustomerCount() {
        long count = customerService.getActiveCustomerCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/{customerId}/exists")
    public ResponseEntity<Boolean> customerExists(@PathVariable String customerId) {
        boolean exists = customerService.customerExists(customerId);
        return ResponseEntity.ok(exists);
    }

    @PostMapping("/{customerId}/regenerate-keys")
    public ResponseEntity<CustomerDto> regenerateKeys(@PathVariable String customerId) {
        try {
            CustomerDto updatedCustomer = customerService.regenerateKeys(customerId);
            return ResponseEntity.ok(updatedCustomer);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}