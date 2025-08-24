package com.nagesh.bank.app.RealTimeBankProject.service;

import com.nagesh.bank.app.RealTimeBankProject.dto.CreateCustomerRequest;
import com.nagesh.bank.app.RealTimeBankProject.entity.Customer;
import com.nagesh.bank.app.RealTimeBankProject.repo.CustomerRepo;
import lombok.Setter;
import org.springframework.stereotype.Service;
//import org.springframework.security.crypto.bcrypt.BCrypt;


@Service
public class CustomerService {


    private final CustomerRepo repo;
    public CustomerService(CustomerRepo repo) {
        this.repo = repo;
    }
    public Customer register(CreateCustomerRequest r) {
       /* var c = Customer.builder()
                .name(r.getName())
                .email(r.getEmail())
                .passwordHash(BCrypt.hashpw(r.getPassword(), BCrypt.gensalt()))
                .build();*/
        Customer cust=new Customer();
        cust.setName(r.getName());
        cust.setEmail(r.getEmail());
        cust.setPasswordHash(r.getPassword());
       // cust.setPasswordHash(BCrypt.hashpw(r.getPassword(), BCrypt.gensalt()));
        return repo.save(cust);
    }

}
