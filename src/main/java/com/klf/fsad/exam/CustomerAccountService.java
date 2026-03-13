package com.klf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerAccountService {

    @Autowired
    private CustomerAccountRepository repo;

    public CustomerAccount insert(CustomerAccount acc){
        return repo.save(acc);
    }

    public CustomerAccount updateName(Long id,String name){

        Optional<CustomerAccount> account = repo.findById(id);

        if(account.isPresent()){
            CustomerAccount a = account.get();
            a.setName(name);
            return repo.save(a);
        }

        return null;
    }

    public CustomerAccount updateStatus(Long id,String status){

        Optional<CustomerAccount> account = repo.findById(id);

        if(account.isPresent()){
            CustomerAccount a = account.get();
            a.setStatus(status);
            return repo.save(a);
        }

        return null;
    }
}