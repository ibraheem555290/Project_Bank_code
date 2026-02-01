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
public class BasicAccount implements BankAccount {

    public String getDescription() {
        return "Basic Bank Account";
    }

    public double getCost() {
        return 0;
    }
}
