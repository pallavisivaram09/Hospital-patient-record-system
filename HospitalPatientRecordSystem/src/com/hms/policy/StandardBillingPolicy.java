package com.hms.policy;

import com.hms.model.Patient;

public class StandardBillingPolicy implements BillingPolicy 
{
    public int calculate(Patient p) 
    {
        return p.getDaysStayed() * 1000;
    }
}
