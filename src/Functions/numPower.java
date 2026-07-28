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
public class numPower {
    public static void main(String[] args) {
        System.out.println("Enter tow noumbers");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First noumbers");
        int num1 = sc.nextInt();
        System.out.println("Enter second noumbers");
        int num2 = sc.nextInt();
        int result = 1;
        for(int i=1;i<=num2;i++){
            result = result*num1;
        }
        System.out.println("result is :"+result);
    }
    
}
