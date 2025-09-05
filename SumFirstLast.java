/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumfirstlast;
import java.util.Scanner;
public class SumFirstLast {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int last = n % 10;
        int first = n;

        while (first >= 10) {
            first /= 10;
        }

        System.out.println("Sum of first and last digit: " + (first + last));
    }

    }
    

