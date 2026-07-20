package com.vinaykalagi93.FirstSpring.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping(path= "/getEmployeeSecrete")
    public String getEmpSecrete(){
        return "Hello Don't Look for Secretes";
    }
}
