/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Ejercicio3 {

      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ingresa un numero: ");
        int n = sc.nextInt();
        System.out.println(n % 2 == 0 ? "es par" : "es impar");
    }
}
