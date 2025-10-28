package com.employ.beantest;

import com.adventnet.mfw.bean.BeanUtil;
import com.adventnet.persistence.DataAccess;
import com.employ.beantest.bean.EmpPersistBean;
import com.employ.beantest.bean.EmpPersistBeanImpl;
import com.employ.beantest.bean.LogPersistBean;
import com.employ.beantest.bean.LogPersistBeanImpl;

import javax.transaction.TransactionManager;

public class TxnTypesDemo {

    public void demoTxnTypes() {
        try{
            TransactionManager txMgr = DataAccess.getTransactionManager();
            EmpPersistBean empBean = (com.employ.beantest.bean.EmpPersistBean) BeanUtil.lookup("EmployeePersistence");
            LogPersistBean logPersistBean = (com.employ.beantest.bean.LogPersistBean) BeanUtil.lookup("LogPersistence");

            //Transaction suspendedTx = null;

            txMgr.begin();

            empBean.createEmp();
            System.out.println("[Main] userBean.createTrip() called (REQUIRES) -> joined TX A");

            logPersistBean.writeLog();

            txMgr.commit();
            System.out.println("[Main] TX A committed");


        }catch(Exception e){
            e.printStackTrace();

        }
    }
}