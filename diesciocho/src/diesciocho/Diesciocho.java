/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diesciocho;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Diesciocho {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a: ");
        int a = sc.nextInt();
        System.out.print("b: ");
        int b = sc.nextInt();
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        System.out.println("mcd " + a);
    }
}