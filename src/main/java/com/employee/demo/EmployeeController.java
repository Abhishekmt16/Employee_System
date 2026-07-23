package com.employee.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/employee")
    public String getEMail(){
        return employeeService.getEmailByID();
    }

    @PostMapping("/employee")
    public void setName(@RequestBody String name){
        employeeService.setNameByID(name);
    }

    @PutMapping("/setEmail")
    public String setEmail(@RequestBody String email){
        return employeeService.setEmailByID(email);
    }

    @DeleteMapping("/deleteName")
    public void deleteName(){
        employeeService.deleteNameById();
    }
}
