package com.employee.demo;

import jakarta.persistence.Id;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


public class EmployeeDTO {


@Autowired
    Employee employee;


    private Integer id;
    private String email_id ;
    private String name;
    private Double salary;

    public EmployeeDTO(Integer id, String email_id, String name, Double salary) {
        this.id = id;
        this.email_id = email_id;
        this.name = name;
        this.salary = salary;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEmail_id() {
        return email_id;
    }

    public String setEmail_id(String email_id) {
        this.email_id = email_id;
        return email_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
