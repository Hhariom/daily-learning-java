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
public class palindromic_Number_Pyramid {
    public static void main(String[] args){
        int row = 5;
        for(int i = 1; i<=row; i++){
            //space
            for(int j=1;j<=row-i;j++){
                System.out.print(" ");   
            }
            for(int j=i; j>=1;j--){
                System.out.print(j);
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
