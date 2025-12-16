package com.hms.policy;

import com.hms.model.Patient;

public interface BillingPolicy 
{
    int calculate(Patient p);
}