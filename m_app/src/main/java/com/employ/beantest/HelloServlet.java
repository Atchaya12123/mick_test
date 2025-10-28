package com.employ.beantest;

import com.adventnet.persistence.DataAccess;
import com.adventnet.persistence.DataAccessException;
import com.employ.pool_exhaution_test.EmployeeDetails;
import com.employ.pool_exhaution_test.MySQLConnectionLoadTest;
import com.employ.relapitest.RelApiEmpDetails;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.transaction.TransactionManager;
import java.io.IOException;

@WebServlet("/emps")
public class HelloServlet extends HttpServlet {
   EmployeeDAO dao = new EmployeeDAO();
   TxnTypesDemo txnTypesDemo = new TxnTypesDemo();
   MickeyPerTxn mickeyBeanTxn = new MickeyPerTxn();
   MickeyPerSupTxn mickeySupBeanTxn = new MickeyPerSupTxn();
   RelApiEmpDetails relApiEmpDetails = new RelApiEmpDetails();
   MySQLConnectionLoadTest mySQLConnectionLoadTest = new MySQLConnectionLoadTest();

   EmployeeDetails empDetails = new EmployeeDetails();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        response.getWriter().println("<h1>Hello, Atchaya! This is a simple servlet.</h1>");
        //TxnUsingBean txnUsingBean = new TxnUsingBean();

        try {
            dao.addEmployee();
           // empDetails.exhaustTest();
            mySQLConnectionLoadTest.check();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h1>"+e.getMessage()+"</h1>");

        }




//    try {
//        TransactionManager txMgr = DataAccess.getTransactionManager();
//        txMgr.begin();
//
//        mickeyBeanTxn.mickBeanTxn(false);
//        mickeySupBeanTxn.mickBeanTxn(false);
//        txMgr.commit();
//
//        mickeySupBeanTxn.mickBeanTxn(true);
//    } catch (Exception e) {
//        System.out.println("EXCEPTION OCCURED!");
//       e.printStackTrace();
//    }

//        try {
//        txnUsingBean.demoTxnUsingBean();
//        System.out.println("Manual Transaction committed.");
//        } catch (Exception e) {
//            System.out.println("Exception occurred: " + e.getMessage());
//            throw new RuntimeException(e);
//        }
    }
}
