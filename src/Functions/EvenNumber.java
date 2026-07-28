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
public class EvenNumber {
    public static boolean isEven(int number){
        return(number%2==0);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please inter number ");
        int number = sc.nextInt();  
        boolean isEven = isEven(number);
        if(isEven){
            System.out.println("even number");
        }else{
            System.out.println("number is odd");
        }
    }
    
}
