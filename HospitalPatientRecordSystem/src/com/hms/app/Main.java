package com.hms.app;

import com.hms.service.*;
import com.hms.model.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        AdmissionService admission = new AdmissionService();
        BillingService billing = new BillingServiceImpl();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Patient ID: ");
            String id = sc.nextLine();

            Patient p = admission.getPatientById(id);
            int bill = billing.calculateBill(p);

            System.out.println("\nPatient Details");
            System.out.println("ID   : " + p.getId());
            System.out.println("Name : " + p.getName());
            System.out.println("Age  : " + p.getAge());
            System.out.println("Ward : " + p.getWard().getName());
            System.out.println("Bill : " + bill);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}
