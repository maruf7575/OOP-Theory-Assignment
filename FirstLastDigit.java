/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package firstlastdigit;

import java.util.Scanner;

public class FirstLastDigit {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int last = n % 10; // Last digit
        int first = n;

        while (first >= 10) { // Loop to find first digit
            first /= 10;
        }

        System.out.println("First digit: " + first);
        System.out.println("Last digit: " + last);
    }
    
}
