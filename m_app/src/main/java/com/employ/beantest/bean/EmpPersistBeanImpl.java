package com.employ.beantest.bean;

import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;

public class EmpPersistBeanImpl implements EmpPersistBean {
    private Persistence persistence;

    @Override
    public void createEmp() throws Exception {
        try {
            persistence = (Persistence) BeanUtil.lookup("Persistence");
            DataObject dob = persistence.constructDataObject();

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
            dob.addRow(r1);
            dob.addRow(r2);
            persistence.add(dob);
        } catch (Exception e) {
            throw new Exception("UserPersistenceImpl.createTrip failed: ", e);
        }
    }
}
