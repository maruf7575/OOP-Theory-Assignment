/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumoddnumbers;

import java.util.Scanner;
public class SumOddNumbers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0;

        int i = 1; // First odd number
        while (i <= n) {
            sum += i; // Add current odd number to sum
            i += 2; // Move to next odd number
        }

        System.out.println("Sum of odd numbers from 1 to " + n + " is: " + sum);
    }
    
}
