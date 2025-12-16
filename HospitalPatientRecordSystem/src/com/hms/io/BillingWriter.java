package com.hms.io;

import com.hms.model.Patient;
import java.io.FileWriter;
import java.io.IOException;

public class BillingWriter 
{

    private String fileName;

    public BillingWriter(String fileName) 
    {
        this.fileName = fileName;
    }

    public void writeBill(Patient p, int amount)
    {
        try (FileWriter fw = new FileWriter(fileName, true)) 
        {
            fw.write("Patient ID : " + p.getId() + "\n");
            fw.write("Name       : " + p.getName() + "\n");
            fw.write("Bill       : " + amount + "\n");
            fw.write("---------------------\n");
        } catch (IOException e) {
            System.out.println("File write error");
        }
    }
}
