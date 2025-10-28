package com.employ.beantest;

import com.adventnet.mfw.bean.BeanUtil;
import com.employ.beantest.bean.EmpPersistBean;
import com.employ.beantest.bean.EmpPersistBeanImpl;

public class TxnUsingBean {

    public void demoTxnUsingBean() {

        try {
            Class.forName("com.employ.beantest.bean.EmpPersistBeanImpl");
            EmpPersistBean empBean = (EmpPersistBeanImpl) BeanUtil.lookup("EmployeePersistence");
            empBean.createEmp();
        } catch (Exception e) {
            System.out.println("Exception in demoTxnUsingBean: " + e.getMessage());
            e.printStackTrace();
        }
    }
}