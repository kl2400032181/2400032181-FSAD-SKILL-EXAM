package com.klf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    CustomerAccountService service;

    @Override
    public void run(String... args) throws Exception {

        CustomerAccount account = new CustomerAccount();

        account.setName("Nikhitha");
        account.setDescription("Premium Account");
        account.setDate(new Date());
        account.setStatus("ACTIVE");

        service.insert(account);

        System.out.println("Record Inserted Successfully");
    }
}