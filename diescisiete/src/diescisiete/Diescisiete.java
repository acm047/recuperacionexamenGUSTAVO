/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diescisiete;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Diescisiete {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("texto: ");
        String texto = sc.nextLine();
        String invertido = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertido += texto.charAt(i);
        }
        System.out.println("invertido: " + invertido);
    }
}