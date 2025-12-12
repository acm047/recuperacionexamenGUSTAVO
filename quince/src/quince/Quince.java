/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quince;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Quince {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("cantidad de numeros: ");
        int n = sc.nextInt();
        double s = 0;
        for (int i = 0; i < n; i++) {
            s += sc.nextDouble();
        }
        System.out.println("promedio: " + (s / n));
    }
}