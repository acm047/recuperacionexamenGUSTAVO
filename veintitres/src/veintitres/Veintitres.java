/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veintitres;

/**
 *
 * @author MAJITO
 */
public class Veintitres {

       public static void main(String[] args) {
        int[] peso = {2,3,4};
        int[] valor = {4,5,6};
        int cap = 5;
        int n = peso.length;
        int[][] dp = new int[n+1][cap+1];
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= cap; j++){
                if(peso[i-1] <= j)
                    dp[i][j] = Math.max(dp[i-1][j], valor[i-1] + dp[i-1][j - peso[i-1]]);
                else
                    dp[i][j] = dp[i-1][j];
            }
        }
        System.out.println("valor maximo: " + dp[n][cap]);
    }
}