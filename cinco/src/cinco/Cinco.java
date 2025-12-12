/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cinco;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Cinco {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ingresa dos números:");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        System.out.println("suma: " + (a + b));
        System.out.println("resta: " + (a - b));
        System.out.println("multiplicacion: " + (a * b));
        System.out.println("division: " + (a / b));
    }
}
