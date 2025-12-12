/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veinticinco;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Veinticinco {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("texto: ");
        String t = sc.nextLine();
        System.out.print("clave (numero): ");
        int k = sc.nextInt();
        String c = "";
        for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);
            if(ch >= 'a' && ch <= 'z')
                c += (char)((ch - 'a' + k) % 26 + 'a');
            else
                c += ch;
        }
        System.out.println("cifrado: " + c);
    }
}