/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.Observer.patterns;

/**
 *
 * @author Windows.11
 */
public class Test {
    public static void main(String[] args) {
        BankTransaction transaction = new BankTransaction();

transaction.addObserver(new CustomerNotification());
transaction.addObserver(new AdminNotification());

transaction.executeTransaction();

    }
    
}
