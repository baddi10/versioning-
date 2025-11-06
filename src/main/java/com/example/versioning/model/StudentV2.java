package com.example.versioning.model;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "student")
public class StudentV2 {
    private String firstName;
    private String lastName;
    private String aadhar;

    public StudentV2() {}
    public StudentV2(String firstName, String lastName, String aadhar) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.aadhar = aadhar;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getAadhar() { return aadhar; }
    public void setAadhar(String aadhar) { this.aadhar = aadhar; }
}
