package com.hms.observer;

import com.hms.model.Ward;

public class WardFullAlert implements BedObserver 
{
    public void update(Ward ward)
    {
        System.out.println("Alert: " + ward.getName() + " ward is full");
    }
}
