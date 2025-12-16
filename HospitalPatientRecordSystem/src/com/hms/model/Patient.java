package com.hms.model;

public class Patient extends Person 
{
    private String id;
    private int daysStayed;
    private Ward ward;

    public Patient(String id, String name, int age, int daysStayed) 
    {
        this.id = id;
        this.name = name;
        this.age = age;
        this.daysStayed = daysStayed;
    }

    public String getId() { return id; }
    public int getDaysStayed() { return daysStayed; }
    public Ward getWard() { return ward; }

    public void setWard(Ward ward) {
        this.ward = ward;
    }
}