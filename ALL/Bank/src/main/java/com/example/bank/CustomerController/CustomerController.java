package com.example.bank.CustomerController;

import com.example.bank.Bank.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    @PostMapping("/add")
    public String addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return "Customer added successfully";
    }

    @PutMapping("/update/{index}")
    public String updateCustomer(@PathVariable int index,
                                 @RequestBody Customer customer) {
        customers.set(index, customer);
        return "Customer updated successfully";
    }

    @DeleteMapping("/delete/{index}")
    public String deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return "Customer deleted successfully";
    }

    @PutMapping("/deposit/{index}/{amount}")
    public String deposit(@PathVariable int index, @PathVariable double amount) {

        if (amount > 0) {
            Customer customer = customers.get(index);

            customer.setBalance(customer.getBalance() + amount);

            return "Deposit successfully";
        }

        return "Invalid amount";
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public String withdraw(@PathVariable int index, @PathVariable double amount) {

        Customer customer = customers.get(index);

        if (amount > 0 && customer.getBalance() >= amount) {

            customer.setBalance(customer.getBalance() - amount);

            return "Withdraw successfully";
        }

        return "Invalid amount or insufficient balance";
    }
}