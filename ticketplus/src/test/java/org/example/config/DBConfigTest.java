package org.example.config;

import org.example.config.DBConfig;
import org.hibernate.Session;

public class DBConfigTest
{
    public static void main(String[] args) {
        testDbConnection();
    }
    public static void testDbConnection()
    {
        System.out.println("Testing DB Connection");
        try {
            Session session = DBConfig.getSession();
            session.close();
            DBConfig.shutdown();
            System.out.println("✅ Test DB PASSED");
        }
        catch (Exception ex) {
            System.out.println("❌ Test DB FAILED");
        }
    }
}