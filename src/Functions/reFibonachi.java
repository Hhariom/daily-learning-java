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
public class reFibonachi {
    public static void main(String[] args) {
        System.out.println("please enter a number");
        Scanner sc= new Scanner(System.in);
        int num= sc.nextInt();
        int a = 0;
        int b=1;
        System.out.print(a+" ");
        for(int i = 2;i<=5;i++){
            System.out.print(b+" ");
            int temp= b;
            b=a+b;
            a=temp;
        }
        System.out.println("");
    }
}
