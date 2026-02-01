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
public class AdminNotification implements Observer {
    public void update(String message) {
        System.out.println("Admin alerted: " + message);
    }
}

