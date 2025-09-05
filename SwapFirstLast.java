/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package swapfirstlast;

import java.util.Scanner;
public class SwapFirstLast {

   
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int last = n % 10;
        int first = n;
        int digits = 0;

        while (first >= 10) {
            first /= 10;
            digits++;
        }

        int middle = (n % (int)Math.pow(10, digits)) / 10;
        int swapped = last * (int)Math.pow(10, digits) + middle * 10 + first;

        System.out.println("Number after swapping first and last digits: " + swapped);
    }
    
}
