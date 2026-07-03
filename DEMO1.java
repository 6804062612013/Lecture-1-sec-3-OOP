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
public class DEMO1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in) ; // referent data type
        final double PI = 3.14 ; // constant
        System.out.println("Input number of circle");
        int n = input.nextInt() ;
        for(int i=0;i<n;i++) {
            double radius = input.nextDouble();
            if (radius > 0) {
            double area = PI * Math.pow(radius, 2) ;
            System.out.println("Circle: "+(i+1) +" radius "+radius +" area= "+String.format ("%.2f", area)); 
           
        }
        else {
                System.err.println("Invalid radius should more than 0 ");
            }
    }
        int x11 = Integer.parseInt("10");//string --> int
         
}
}
