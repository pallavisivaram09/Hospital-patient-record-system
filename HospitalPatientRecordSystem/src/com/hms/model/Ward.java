package com.hms.model;

import java.util.*;

public class Ward 
{
    private String name;
    private int capacity;
    private List<Patient> patients = new ArrayList<>();

    public Ward(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() { return name; }

    public boolean isFull() {
        return patients.size() >= capacity;
    }

    public void addPatient(Patient p) {
        patients.add(p);
    }
}