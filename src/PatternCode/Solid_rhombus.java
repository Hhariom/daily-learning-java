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
public class Solid_rhombus {
    public static void main(String[] args){
        int row = 5;
        for(int i=1;i<=5; i++){
            //space print
            for(int j=row;j>=i;j--){
                System.out.print(" ");
            }
            for(int j=1;j<=row;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
