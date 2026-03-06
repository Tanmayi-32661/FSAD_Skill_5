package com.klu.Skill5;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id = 501;
    private String name = "Full Stack Development";
    private String dateOfCompletion = "2026";

    public void displayCertification() {
        System.out.println("Certification ID: " + id);
        System.out.println("Certification Name: " + name);
        System.out.println("Date of Completion: " + dateOfCompletion);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + dateOfCompletion;
    }
}