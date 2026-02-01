/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.singlton.pattern;

/**
 *
 * @author Windows.11
 */
public class BankDatabase {
     private static BankDatabase instance;

    // constructor خاص
    private BankDatabase() {
        System.out.println("Database Connected");
    }

    public static BankDatabase getInstance() {
        if (instance == null) {
            instance = new BankDatabase();
        }
        return instance;
    }

    
}
    
    
    
    

