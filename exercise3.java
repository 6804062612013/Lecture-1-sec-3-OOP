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
public class exercise3 {
    public static void main(String[] args) {
        System.out.println("Enter three points for a triangle: ");
        Scanner sc = new Scanner(System.in) ;
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        
        double side1 = Math.sqrt( (Math.pow((x1-x2),2)) + (Math.pow((y1-y2),2)) );
        double side2 = Math.sqrt( (Math.pow((x2-x3),2)) + (Math.pow((y2-y3),2)) );
        double side3 = Math.sqrt( (Math.pow((x1-x3),2)) + (Math.pow((y1-y3),2)) );
        
        double s = (side1 + side2 + side3)/2.0;
        double area = Math.sqrt( s*(s - side1)*(s - side2)*(s - side3));
        System.out.println("The area of the triangle is "+area);
    }
}
