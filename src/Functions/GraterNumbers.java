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
public class GraterNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter first number :");
        int num1 = sc.nextInt();
        System.out.print("enter second number :");
        int num2= sc.nextInt();
        
        while(num1 != num2){
            if(num1>num2){
                num1 = num1-num2;
            }else{
                num2 = num2-num1;
            }
            
        }
        System.out.println("your GCD is : "+num2);
    }
}
