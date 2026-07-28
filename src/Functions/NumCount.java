/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Functions;
import java.util.*;
/**
 *
 * @author hp
 */
public class NumCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Do you want to print number if yes enter 1 if no inter 0");
        int input =sc.nextInt();
        int positiv = 0;
        int negative=0;
        int zero=0; 
        while(input == 1){
                System.out.println("enter the number");
                int num = sc.nextInt();
                
                if(num>0){
                     positiv++;
                }else if(num==0){
                     zero++;
                }else{
                     negative++;
                }
                
                System.out.println("Do you want to print number if yes enter 1 if no inter 0");
                input = sc.nextInt();
        }
                System.out.println("you result is ");
                System.out.println("posatuve Nummver"+positiv);
                System.out.println("negative Number"+negative);
                System.out.println("Total zero you have intered"+zero);
    }
}
