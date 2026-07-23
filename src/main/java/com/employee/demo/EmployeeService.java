package com.employee.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeDTO employeeDTO;

    @Autowired
    EmployeeRepo employeeRepo;

    public String getEmailByID() {
        return employeeRepo.getEmailByID();
    }

    public void setNameByID(String name) {
         employeeRepo.setNameById();
    }

    public String setEmailByID(String email) {
        return employeeRepo.setEmailById(setEmailByID(employeeDTO.setEmail_id(email)));
    }

    public void deleteNameById() {
        employeeRepo.deleteNameById();
    }
}
