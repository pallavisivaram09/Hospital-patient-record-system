package com.hms.service;

import com.hms.model.*;
import com.hms.exception.*;

import java.util.*;

public class AdmissionService 
{

    private Ward general = new Ward("GENERAL", 10);
    private Map<String, Patient> patientMap = new HashMap<>();

    public AdmissionService() 
    {

        Patient p1 = new Patient("P001", "Rahul", 40, 3);
        p1.setWard(general);

        Patient p2 = new Patient("P002", "Anita", 30, 2);
        p2.setWard(general);

        Patient p3 = new Patient("P003", "Suresh", 55, 5);
        p3.setWard(general);

        Patient p4 = new Patient("P004", "Kavya", 28, 1);
        p4.setWard(general);

        Patient p5 = new Patient("P005", "Ramesh", 60, 7);
        p5.setWard(general);
     
        general.addPatient(p1);
        general.addPatient(p2);
        general.addPatient(p3);
        general.addPatient(p4);
        general.addPatient(p5);

        patientMap.put(p1.getId(), p1);
        patientMap.put(p2.getId(), p2);
        patientMap.put(p3.getId(), p3);
        patientMap.put(p4.getId(), p4);
        patientMap.put(p5.getId(), p5);
    }

   
    public Patient getPatientById(String id) throws InvalidPatientStateException {
        if (!patientMap.containsKey(id))
            throw new InvalidPatientStateException("Patient not found");
        return patientMap.get(id);
    }
}
