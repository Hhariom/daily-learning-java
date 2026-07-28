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
public class OddNumSum {
    public static void addOddNum(int n){
        int num=0;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                num=num+i;
            } 
        }
        System.out.println("the sum of num"+num);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n= sc.nextInt();
        addOddNum(n);
    }
}
