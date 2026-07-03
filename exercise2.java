/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecture1sec3;

import java.util.Scanner;

/**
 *
 * @author student
 */
public class exercise2 {
    public static void main(String[] args) {
        System.out.println("Enter the monthly saving amount: ");
        Scanner scan1 = new Scanner(System.in);
        final double money_per_month  = scan1.nextDouble() ; // money every month
        double money = 0;
        int n = 6;
        
        for(int i = 0; i<n ; i++) {
            money = (money_per_month+money)*((1.0 + 0.00417)) ;
        }
        System.out.println("After "+n+" month the account value is "+money);
        
    }
}
