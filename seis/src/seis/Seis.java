/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package seis;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Seis {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa los grados celsius:");
        double c = sc.nextDouble();
        double f = (c * 9 / 5) + 32;
        System.out.println("fahrenheit: " + f);
    }
}
