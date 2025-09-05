/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package productdigits;

import java.util.Scanner;
public class ProductDigits {

    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int product = 1, temp = n;

        while (temp != 0) {
            product *= temp % 10; // Multiply last digit
            temp /= 10; // Remove last digit
        }

        System.out.println("Product of digits of " + n + " is: " + product);
    }
    
}
