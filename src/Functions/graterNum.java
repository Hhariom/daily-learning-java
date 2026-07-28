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
public class graterNum {
    public static void grater(int num1,int num2) {
       if(num1>num2){
           System.out.println("num1 is grater");
       }else{
           System.out.println("num2 is grater");
       }
    }
    public static void main(String[] args) {
        System.out.println("please enter the number");
        Scanner sc = new Scanner(System.in);
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        grater(num1,num2);
    }
    
}
