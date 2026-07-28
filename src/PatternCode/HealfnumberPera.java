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
public class HealfnumberPera {
    public static void main(String[] args){
        int row = 5;
        for(int i = row; i>=1; i--){
            for(int j = 1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
