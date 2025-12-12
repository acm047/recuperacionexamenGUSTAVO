/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ocho;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Ocho {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa un numero:");
        int n = sc.nextInt();
        int cantidad = String.valueOf(n).length();
        System.out.println("digitos: " + cantidad);
    }
}
