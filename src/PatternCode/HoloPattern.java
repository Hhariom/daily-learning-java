/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PatternCode;

/**
 *
 * @author hp
 */
public class HoloPattern {
    public static void main (String[] args){
        int n = 5;
        for(int i=1; i<n; i++){
            for(int j= 1; j<=n; j++){
                if(i==1 || i==n-1 ||j==1||j==n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
    }
    }
}
