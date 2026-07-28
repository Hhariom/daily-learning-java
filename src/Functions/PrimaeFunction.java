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
public class PrimaeFunction {
    public static boolean Isprime(int number){
        if(number<=1){
            return false;
        }else{
            for(int i =2;i<number;i++){
                if(number%i==0){
                    return false;
                }  else{
                    return true;
            }
            }
              
        
    }
        
        return number%2==0;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please input the number");
        int number = sc.nextInt();
        boolean prime = Isprime(number);
        if(prime == true){
            System.out.println("prime");
        }else{
            System.out.println("nonPrime");
        }
    }
    
}
