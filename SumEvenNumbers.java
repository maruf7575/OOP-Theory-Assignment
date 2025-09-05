/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumevennumbers;

import java.util.Scanner;
public class SumEvenNumbers {

 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;

        int i = 2; // First even number
        while (i <= n) {
            sum += i; // Add current even number to sum
            i += 2; // Move to next even number
        }

        System.out.println("Sum of even numbers from 1 to " + n + " is: " + sum);
    }
}
    
    

