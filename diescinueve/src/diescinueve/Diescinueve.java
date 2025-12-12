/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diescinueve;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Diescinueve {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("numero: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++)
            System.out.println(n + " a " + i + " = " + (n * i));
    }
}
