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
public class NewClass {
    public static void main(String[] args){
        int row = 4;
        
        for(int i=1;i<=row;i++){
            int star =i;
            for(int j=1;j<=row-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=star;j++){
                if(i%2==0){
                   star=i+1;
                }else{
                    star=i;
                }
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
    
}
