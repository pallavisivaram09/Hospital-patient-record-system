package com.hms.io;

import java.io.*;
import java.util.*;

public class CsvReader
{
    public List<String[]> read(String fileName) 
    {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                rows.add(line.split(","));
            }
        } catch (Exception e) 
        {
            System.out.println("CSV read error");
        }
        return rows;
    }
}
