/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package veinticuatro;

/**
 *
 * @author MAJITO
 */
public class Veinticuatro {
    static boolean v(int[][] s, int f, int c, int n){
        for(int i=0;i<9;i++)
            if(s[f][i]==n || s[i][c]==n) return false;
        int fi=(f/3)*3, ci=(c/3)*3;
        for(int i=0;i<3;i++)
            for(int j=0;j<3;j++)
                if(s[fi+i][ci+j]==n) return false;
        return true;
    }
    static boolean r(int[][] s){
        for(int f=0;f<9;f++){
            for(int c=0;c<9;c++){
                if(s[f][c]==0){
                    for(int n=1;n<=9;n++){
                        if(v(s,f,c,n)){
                            s[f][c]=n;
                            if(r(s)) return true;
                            s[f][c]=0;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args){
        int[][] s = {
            {5,3,0,0,7,0,0,0,0},
            {6,0,0,1,9,5,0,0,0},
            {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3},
            {4,0,0,8,0,3,0,0,1},
            {7,0,0,0,0,0,0,0,6},
            {0,6,0,0,0,0,2,8,0},
            {0,0,0,4,1,9,0,0,5},
            {0,0,0,0,8,0,0,7,9}
        };
        r(s);
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++)
                System.out.print(s[i][j]+" ");
            System.out.println();
        }
    }
}