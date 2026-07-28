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
public class Pascals_Triangle {
    public static void main(String[] args){
        int row = 5;
        for(int i=1;i<=5; i++){
            //space print
            for(int j=1;j<=i;j++){
                if(i==j||j==1){
                    System.out.print(1);
                }else{
                    System.out.print(i-1);
                }
            }
            System.out.println();
        }
    }
}
