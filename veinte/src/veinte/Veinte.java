/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veinte;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Veinte {

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[5];
        System.out.println("ingresa 5 numeros:");
        for (int i = 0; i < 5; i++)
            nums[i] = sc.nextInt();
        System.out.println("sin duplicados:");
        for (int i = 0; i < 5; i++) {
            boolean rep = false;
            for (int j = 0; j < i; j++)
                if (nums[i] == nums[j])
                    rep = true;
            if (!rep)
                System.out.println(nums[i]);
        }
    }
}