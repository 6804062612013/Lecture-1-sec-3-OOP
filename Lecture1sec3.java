/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lecture1sec3; // Folder Nsme For Keep

import java.util.Scanner;


/**
 *
 * @author student
 */
public class Lecture1sec3 {  // public only 1 per file 

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in) ;
        System.out.println("Input Radius");
        double raduis = sc.nextDouble() ;
        double area = 3.14*raduis*raduis;
        System.out.println("Area="+area);
     
    }
    
}
