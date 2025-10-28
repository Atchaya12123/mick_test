package com.employ.beantest;

import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;

public class MickeyPerTxn {

    private Persistence per;


    public void mickBeanTxn(boolean test) throws Exception {

        per = (Persistence) BeanUtil.lookup("Persistence");

        DataObject dob1 = per.constructDataObject();


        Row r1 = new Row("Employee");


        r1.set("FIRST_NAME", "Atchaya");
        r1.set("LAST_NAME", "S");
        r1.set("EMAIL", "atchaya.s@example.com");
        r1.set("PHONE_NUMBER", "9876543210");
        r1.set("SALARY", "123.0");


        dob1.addRow(r1);
        if(test) {
            System.out.println("Throwing exception to test transaction rollback");
            throw new RuntimeException("Simulating failure in MickeyBeanTxn");
        }
        per.add(dob1);


    }
}
