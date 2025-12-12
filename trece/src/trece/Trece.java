/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trece;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Trece {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[5];
        for (int i = 0; i < 5; i++) {
            n[i] = sc.nextInt();
        }
        for (int i = 0; i < 5; i++) {
            for (int j = i + 1; j < 5; j++) {
                if (n[j] < n[i]) {
                    int aux = n[i];
                    n[i] = n[j];
                    n[j] = aux;
                }
            }
        }
        for (int i = 0; i < 5; i++) {
            System.out.println(n[i]);
        }
    }
}