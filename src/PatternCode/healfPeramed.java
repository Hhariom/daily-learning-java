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
public class healfPeramed {
    public static void main (String[] args){
        int row = 4;
        for(int i =row; i>=1; i--){
            for(int c=1;c<i;c++){
                    System.out.print(" ");
                }
            for(int s= 0; s<=row-i;s++){
                System.out.print("*");
            }
            System.out.println();
            }
            
        }
    }
