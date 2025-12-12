/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vientiuno;

import java.util.Scanner;

/**
 *
 * @author MAJITO
 */
public class Vientiuno {

    
    
    public static void mover(int n, char o, char d, char a){
        if(n == 0) return;
        mover(n - 1, o, a, d);
        System.out.println(o + " = " + d);
        mover(n - 1, a, d, o);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("numero de discos: ");
        int n = sc.nextInt();
        mover(n, 'a', 'c', 'b');
    }
}