/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package BitMask;
import java.util.*;
/**
 *
 * @author hp
 */
public class isPowerof2 {
    public static void main(String[] args) {
        System.out.println("please enter your number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num !=0 &&(num &(num-1))==0){
            System.out.println("the number is devisible by 2");
            
        }else{
            System.out.println("the number is not devisible ");
        }
    }
    
}
