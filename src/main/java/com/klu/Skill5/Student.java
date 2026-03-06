package com.klu.Skill5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 32661;
    private String name = "Tanmayi";
    private String gender = "Female";

    @Autowired   // Spring automatically injects Certification object
    private Certification certification;

    public void displayStudent() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Certification Details:");
        System.out.println(certification);
    }
}