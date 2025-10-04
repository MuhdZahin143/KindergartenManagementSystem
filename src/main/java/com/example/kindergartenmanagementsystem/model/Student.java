package com.example.kindergartenmanagementsystem.model;

import java.time.LocalDate;
import java.time.Period;

public class Student {
    private int id;
    private String name;
    private LocalDate birthDate;
    private int age;
    private String address;
    private String allergies;

    // Constructor dengan auto-calculate age
    public Student(int id, String name, LocalDate birthDate, String address, String allergies) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.age = calculateAge(birthDate);
        this.address = address;
        this.allergies = allergies;
    }

    // Constructor untuk new student (tanpa ID)
    public Student(String name, LocalDate birthDate, String address, String allergies) {
        this(0, name, birthDate, address, allergies);
    }

    // Method untuk calculate age dari birth date
    private int calculateAge(LocalDate birthDate) {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
    this.birthDate = birthDate;
    this.age = calculateAge(birthDate); 
}

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAllergies() {
        return allergies;
    }

    public void setAllergies(String allergies) {
        this.allergies = allergies;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}