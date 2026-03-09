/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ice5.decisionstructures;
import javax.swing.*;

/**
 *
 * @author lab_services_student
 */
public class ICE5DecisionStructures {

    public static void main(String[] args) {
        int Number;
        int Age;
        int Mark;
        boolean HasLicense;
        boolean Control = true;
        
        // Question 1
        
        Number = InputInteger("Input a number");
        if (Number > 10) {
            JOptionPane.showMessageDialog(null, "The number is greater than 10");
        }
        
        //Question 2
        
        while (Control) {
            try {
                Mark = InputInteger("Enter your mark");
                if (Mark < 0 || Mark > 100) {
                    throw new IllegalArgumentException();
                }
                if (Mark > 50) {
                    JOptionPane.showMessageDialog(null, "You passed the exam");
                } else {
                    JOptionPane.showMessageDialog(null, "You failed the exam");
                }
                Control = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Please enter a valid integer between 0 and 100");
            }
        }
        
        //Question 3
        
        Age = InputInteger("Input your age");
        if (Age >= 18) {
            JOptionPane.showMessageDialog(null, "You are elligible to vote");
            JOptionPane.showMessageDialog(null, "Please proceed to registration");
            JOptionPane.showMessageDialog(null, "Bring your ID document");
        }
        
        //Question 4
        
        if (Age >= 18) {
            HasLicense = JOptionPane.showConfirmDialog(null, "Do you have your license?") == JOptionPane.YES_NO_OPTION;
            if (HasLicense) {
                JOptionPane.showMessageDialog(null, "You are allowed to drive");
            } else {
                JOptionPane.showMessageDialog(null, "You need a driver's license");
            }
        } else {
            JOptionPane.showMessageDialog(null, "You are too young to drive");
        }
    }
    public static int InputInteger(String Prompt) {
        boolean Control = true;
        String Input;
        int Number = 0;
        while (Control) {
            Input = JOptionPane.showInputDialog(Prompt);
            if (Input == null) {
                System.exit(0);
            }   
            try {
                Number = Integer.parseInt(Input);
                Control = false;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Please enter an integer");
            }
        }
        return Number;
    }
}