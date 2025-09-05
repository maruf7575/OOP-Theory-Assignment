/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package countdigits;
import java.util.Scanner;
public class CountDigits {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int count = 0, temp = n;

        while (temp != 0) {
            temp /= 10; // Remove last digit
            count++;
        }

        System.out.println("Number of digits in " + n + " is: " + count);
    }
    
}
