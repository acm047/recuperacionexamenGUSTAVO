/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veintidos;

import java.util.Arrays;

/**
 *
 * @author MAJITO
 */
public class Veintidos {

    public static void main(String[] args) {
        int inf = 999;
        int[][] g = {
            {0, 1, 4, inf},
            {1, 0, 2, 7},
            {4, 2, 0, 3},
            {inf, 7, 3, 0}
        };
        int n = g.length;
        int[] dist = {0, inf, inf, inf};
        boolean[] visitado = new boolean[n];
        for(int k = 0; k < n; k++) {
            int min = -1;
            for(int i = 0; i < n; i++)
                if(!visitado[i] && (min == -1 || dist[i] < dist[min]))
                    min = i;
            visitado[min] = true;
            for(int j = 0; j < n; j++)
                if(dist[min] + g[min][j] < dist[j])
                    dist[j] = dist[min] + g[min][j];
        }
        System.out.println(Arrays.toString(dist));
    }
}