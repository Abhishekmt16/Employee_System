package com.employee.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface EmployeeRepo extends JpaRepository<Employee,Integer> {

    public String getEmailByID();

    public String setNameById();

    public Double setEmailById();

    public void deleteNameById();


    String setEmailById(String s);
}
