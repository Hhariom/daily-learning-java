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
public class AddFunctions {
    public static void product(int a,int b){
        int c= a*b;
        System.out.println("Your products of 2 numbers"+c);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter 1st number");
        int firstNumber = sc.nextInt();
        System.out.println("Please enter 2ed number");
        int secondNumber =sc.nextInt();
        product(firstNumber,secondNumber);
        
    }
    
}
