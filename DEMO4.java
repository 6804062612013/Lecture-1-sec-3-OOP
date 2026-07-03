/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lecture1sec3;

/**
 *
 * @author student
 */
public class DEMO4 {
    public static void main(String[] args) {
        int score = 70;
        char grade = 'F';
        if(score>= 80) {
            grade = 'A' ;
        }
        else if (score>=70) {
            grade = 'B' ;
        } 
        else if(score>=60) {
            grade = 'C' ;
        }
        else {
            grade = 'F';
        }
}
}
