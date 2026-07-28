/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Strings;
import java.util.*;
/**
 *
 * @author hp
 */
public class replaceChar {
    public static void main(String[] args) {
        String orig;
        String out = "";
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your string");
        orig = sc.nextLine();
        System.out.println("Your string is "+ orig);
        
        for(int i = 0;i<orig.length();i++){
            if(orig.charAt(i)=='e'){
              out +='i';
                 
            }else{
                out += orig.charAt(i);
            }
        }
        System.out.println("OutPut is: "+out);
    }
    
}
