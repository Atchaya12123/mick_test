package com.employ.beantest;

import com.adventnet.ds.query.*;
import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.*;

import java.util.Iterator;

public class MickeyPerSupTxn {

    public void mickBeanTxn(boolean test) throws Exception {

        ReadOnlyPersistence perSup;
        perSup = (ReadOnlyPersistence) BeanUtil.lookup("CachedPersistence");

//        Table table = new Table("Employee","Emp");
//        SelectQuery select = new SelectQueryImpl(table);
//        select.addSelectColumn(new Column("Emp","*"));

        if(test) {
            System.out.println("Throwing exception to test transaction rollback");
            throw new RuntimeException("Simulating failure in Mickey_SUPPORT_BeanTxn");
        }

        DataObject dob = perSup.get("Employee", (Criteria) null);
        Iterator<Row> it = dob.getRows("Employee");

        while (it.hasNext()) {
            Row r = it.next();
            Long id = (Long) r.get("EMPLOYEE_ID");
            String name = (String) r.get("FIRST_NAME");
            System.out.println("id=" + id + " name=" + name);
        }






    }
}
