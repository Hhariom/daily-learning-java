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
public class Average {
    public static void averagefunction(int a,int b,int c){
            int average = (a+b+c)/3;
            System.out.println("your average is :"+average);
        }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter 3 numbers");
        int num1=sc.nextInt();
        int num2 =sc.nextInt();
        int num3 = sc.nextInt();
        averagefunction(num1,num2,num3);
    }
    
}
