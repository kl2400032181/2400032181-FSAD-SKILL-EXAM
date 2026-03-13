package com.klf.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
public class CustomerAccountController {

    @Autowired
    CustomerAccountService service;

    @PostMapping("/insert")
    public CustomerAccount insert(@RequestBody CustomerAccount acc){
        return service.insert(acc);
    }

    @PutMapping("/updateName/{id}")
    public CustomerAccount updateName(@PathVariable Long id,@RequestParam String name){
        return service.updateName(id,name);
    }

    @PutMapping("/updateStatus/{id}")
    public CustomerAccount updateStatus(@PathVariable Long id,@RequestParam String status){
        return service.updateStatus(id,status);
    }
}
