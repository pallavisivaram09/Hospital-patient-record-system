package com.hms.service;

import com.hms.model.Patient;

public abstract class BillingService
{
    public abstract int calculateBill(Patient p);
}
