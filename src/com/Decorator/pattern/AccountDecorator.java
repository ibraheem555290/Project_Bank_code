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
public abstract class AccountDecorator implements BankAccount {
    protected BankAccount account;

    public AccountDecorator(BankAccount account) {
        this.account = account;
    }
}

