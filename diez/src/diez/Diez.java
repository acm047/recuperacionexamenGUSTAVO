/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diez;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Diez {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa un texto:");
        String texto = sc.nextLine();
        String invertida = "";
        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }
        if (texto.equalsIgnoreCase(invertida)) {
            System.out.println("es palindromo");
        } else {
            System.out.println("no es palindromo");
        }
    }
}
