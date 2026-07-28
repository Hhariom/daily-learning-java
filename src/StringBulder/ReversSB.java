/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package StringBulder;
import java.util.*;
/**
 *
 * @author hp
 */
public class ReversSB {
    public static void main(String[] args) {
//        System.out.println("please enter your string");
//        Scanner sb = new Scanner(System.in);
        StringBuilder input = new StringBuilder("Hello");
        
        for(int i = 0;i<input.length()/2;i++){
            
            int front = i;
           int back = input.length()-1-i;
           
            char fontChar = input.charAt(front);
            char lastChar = input.charAt(back);
            
           
           
           input.setCharAt(front, lastChar);
           input.setCharAt(back, fontChar);
        }
        System.out.println("this revers string is "+ input);
    }
}
