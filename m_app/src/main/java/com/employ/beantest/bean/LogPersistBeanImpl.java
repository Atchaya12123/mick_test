package com.employ.beantest.bean;

import com.adventnet.persistence.DataObject;
import com.adventnet.persistence.Persistence;
import com.adventnet.persistence.Row;
import com.adventnet.mfw.bean.BeanUtil;

public class LogPersistBeanImpl implements LogPersistBean {

    private Persistence per;
    @Override
    public void writeLog() throws Exception {

        try {
            per = (Persistence) BeanUtil.lookup("PersistenceNoSupport");
            DataObject dob = per.constructDataObject();
            Row row = new Row("Log");
            row.set("MESSAGE", "Hello from LogPersistBeanImpl");
            dob.addRow(row);
            per.add(dob);
            throw new RuntimeException("Simulating failure");
        } catch (Exception e) {
            throw new Exception("LogPersistenceImpl.writeLog failed", e);
        }

    }
}
