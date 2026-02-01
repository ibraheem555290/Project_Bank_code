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
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       BankDatabase db1 = BankDatabase.getInstance();
BankDatabase db2 = BankDatabase.getInstance();

System.out.println(db1 == db2); // true
 
        
        
        
    }
    
}
