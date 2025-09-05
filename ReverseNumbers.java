/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.javaarea.reversenumbers;

import java.util.Scanner; 
public class ReverseNumbers {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number");
        int n= sc.nextInt();
        System.out.println("Natural numbers in reverse order:");
        while(n>=1){
            System.out.println(n+"");
            n--;
        }
    }
}
