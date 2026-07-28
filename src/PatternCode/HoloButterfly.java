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
public class HoloButterfly {
    public static void main(String[] args){
        int row =5;
        for(int i = 1; i <= row; i++){
            for(int j=1;j<=i;j++){
                if(j==1||j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            for(int j=1;j<=2*(row-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                if(j==1||j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(int i =5;i>=1;i--){
            for(int j=1;j<=i;j++){
                if(j==1||j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }            }
            for(int j=1;j<=2*(row-i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                if(j==1||j==i){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }            }
            System.out.println();
        }
    }
}
