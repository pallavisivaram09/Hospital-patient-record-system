package com.hms.io;

import com.hms.model.Patient;
import java.util.*;

public class PatientsCsvReader extends CsvReader
{
    private String fileName;

    public PatientsCsvReader(String fileName)
    
    {
        this.fileName = fileName;
    }

    public List<Patient> loadPatients() {

        List<Patient> patients = new ArrayList<>();
        List<String[]> rows = read(fileName);   

        for (String[] row : rows) {
            Patient p = new Patient(
                    row[0],                    
                    row[1],                    
                    Integer.parseInt(row[2]),  
                    Integer.parseInt(row[3])   
            );
            patients.add(p);
        }
        return patients;
    }
}
