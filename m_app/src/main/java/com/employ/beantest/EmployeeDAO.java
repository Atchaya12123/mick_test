package com.employ.beantest;
import com.adventnet.persistence.*;


public class EmployeeDAO {

    public void addEmployee() throws DataAccessException {

            Row r1 = new Row("Employee");
        Row r2 = new Row("Employee");

            r1.set("FIRST_NAME", "Atchaya");
            r1.set("LAST_NAME", "S");
            r1.set("EMAIL", "atchaya.s@example.com");
            r1.set("PHONE_NUMBER", "9876543210");
            r1.set("SALARY", "123.0");

            r2.set("FIRST_NAME", "Atchaya");
            r2.set("LAST_NAME", "S");
            r2.set("EMAIL", "atchaya.s@example.com");
            r2.set("PHONE_NUMBER", "9876543210");
            r2.set("SALARY", "123.0");


        DataObject dataObject = new WritableDataObject();

            dataObject.addRow(r1);
        dataObject.addRow(r2);
            DataAccess.add(dataObject);

            System.out.println("Employee inserted successfully!");

        }
    }

