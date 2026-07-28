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
public class OneToForteenPiramet {
    public static void main(String[] args){
        int row =5;
        int counter=1;
        
        for(int i =1; i<=row; i++){
            for(int j=1; j<=i; j++){
                System.out.print(counter+" ");
                            counter++;
            }
            System.out.println();
        }
    }
}
