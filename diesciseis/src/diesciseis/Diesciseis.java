/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diesciseis;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Diesciseis {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Texto: ");
        String t = sc.nextLine();
        int v = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.toLowerCase().charAt(i);
            if (c=='a' || c=='e' || c=='i' || c=='o' || c=='u') {
                v++;
            }
        }
        System.out.println("Vocales: " + v);
    }
}