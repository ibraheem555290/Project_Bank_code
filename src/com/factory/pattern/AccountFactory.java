/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.factory.pattern;

/**
 *
 * @author Windows.11
 */
public class AccountFactory {
     public static Account createAccount(String type) {
        switch (type) {
            case "CURRENT":
                return new CurrentAccount();
            case "SAVINGS":
                return new SavingsAccount();
            case "INVESTMENT":
                return new InvestmentAccount();
            default:
                throw new IllegalArgumentException("Invalid account type");
        }
    }
    
}
