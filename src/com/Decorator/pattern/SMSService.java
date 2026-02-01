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
public class SMSService extends AccountDecorator {

    public SMSService(BankAccount account) {
        super(account);
    }

    public String getDescription() {
        return account.getDescription() + ", SMS Service";
    }

    public double getCost() {
        return account.getCost() + 5;
    }
}
