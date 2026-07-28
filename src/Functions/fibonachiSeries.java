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
public class fibonachiSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number you want fibonachi");
        int num =sc.nextInt();
        int a=0;
        int b=1;
        int c=0;
        System.out.print(a+" ");
        if(num>1){
            for(int i = 2;i<=num;i++){
                System.out.print(b+" ");
                int temp = b;
                b=a+b;
                a=temp;
            }
            System.out.println("");
        }
    }
    
}
