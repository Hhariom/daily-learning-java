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
public class NumberPyramid {
    public static void main(String[] args){
        int row = 5;
        for(int i=1;i<=row;i++){
            //space
            for(int j= 1;j<=row-i;j++){
                System.out.print(" ");
            }
            //number
            for(int j= 1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}
