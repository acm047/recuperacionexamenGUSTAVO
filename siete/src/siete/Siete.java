/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package siete;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Siete {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa un numero:");
        int n = sc.nextInt();
        int factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println("factorial: " + factorial);
    }
}