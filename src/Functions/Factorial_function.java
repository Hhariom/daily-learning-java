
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
public class Factorial_function {
    public static void factorialFunction(int a){
        int finalFactorial=1;
        if(a<0){
            System.out.println("This is negative number");
            return;
        }
        for(int i=a;i>=1;i--){
             finalFactorial = finalFactorial*i;
        }
        System.out.println("the final answer is :" + finalFactorial);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("pleasse enter the number for favtorial");
        int factorial=sc.nextInt();
        factorialFunction(factorial);
    }
}
