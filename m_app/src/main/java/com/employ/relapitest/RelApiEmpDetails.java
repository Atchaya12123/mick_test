package com.employ.relapitest;

import com.adventnet.db.api.RelationalAPI;
import com.adventnet.ds.query.DataSet;

import java.sql.Connection;


public class RelApiEmpDetails {

    public void relApiImpl(){
        RelationalAPI relapi = RelationalAPI.getInstance();
        Connection conn = null;
        DataSet ds = null;

        try {
            // Get connection
            conn = relapi.getConnection();
            Thread.sleep(31000);

            // Your SELECT query
            String selectQuery = "SELECT EMPLOYEE_ID, FIRST_NAME FROM Employee";

            // Execute query
            ds = relapi.executeQuery(selectQuery, conn);

            // Process the result
            while (ds.next()) {
                Long empId = (Long) ds.getValue("EMPLOYEE_ID");
                String firstName = (String) ds.getValue("FIRST_NAME");

                System.out.println("Employee ID: " + empId +
                        ", Name: " + firstName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (ds != null) ds.close();
                if (conn != null) conn.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        }
    }
