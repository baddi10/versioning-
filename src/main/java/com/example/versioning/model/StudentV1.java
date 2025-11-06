package com.example.versioning.model;

import jakarta.xml.bind.annotation.XmlRootElement;


@XmlRootElement(name = "student")
public class StudentV1 {
    private String name;
    private int age;

    public StudentV1() {}
    public StudentV1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
