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
public class Exercise1 {
    public static void main(String[] args) {
        Scanner scan1 = new Scanner(System.in);
        System.out.println("Input Temperature(fahrenhiet)");
        double fahrenheit = scan1.nextDouble();
        double celsius = (5.0/9)*(fahrenheit-32);
        System.out.println("temperature is "+celsius+" celcius");
    }
}
