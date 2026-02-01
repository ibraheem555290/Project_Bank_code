/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.Decorator.pattern;

/**
 *
 * @author Windows.11
 */
public class Test {
     public static void main(String[] args) {
          BankAccount myAccount = new BasicAccount();
        myAccount = new SMSService(myAccount);
        myAccount = new InternetBankingService(myAccount);

        System.out.println(myAccount.getDescription());
        System.out.println("Cost: " + myAccount.getCost());
         
         
         
     }
    
}
