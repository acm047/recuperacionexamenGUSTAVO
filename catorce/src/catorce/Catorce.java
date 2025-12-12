/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package catorce;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Catorce {

       public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] d = {1, 3, 5, 7, 9};
        System.out.print("numero a buscar: ");
        int b = sc.nextInt();
        int i = 0, f = d.length - 1;
        while (i <= f) {
            int m = (i + f) / 2;
            if (d[m] == b) {
                System.out.println("encontrado");
                return;
            }
            if (b < d[m]) {
                f = m - 1;
            } else {
                i = m + 1;
            }
        }
        System.out.println("no encontrado");
    }
}
