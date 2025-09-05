/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumdigits;

import java.util.Scanner;

public class SumDigits {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int sum = 0, temp = n;

        while (temp != 0) {
            sum += temp % 10; // Add last digit
            temp /= 10; // Remove last digit
        }

        System.out.println("Sum of digits of " + n + " is: " + sum);
    }
    
}
