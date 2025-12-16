package com.hms.service;

import com.hms.model.Patient;
import com.hms.policy.*;

public class BillingServiceImpl extends BillingService
{

    private BillingPolicy policy = new StandardBillingPolicy();

    public int calculateBill(Patient p) 
    {
        return policy.calculate(p);
    }
}