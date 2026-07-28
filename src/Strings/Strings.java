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
public class Strings {
    public static void main(String [] args){
        int size;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("please inter the size of an arry");
        size = sc.nextInt();
        String arryOfString [] = new String[size];
        System.out.println("please enter the value of your arry: "+size);
        
        for(int i=0;i<size;i++){
             arryOfString[i] = sc.next();
        }
        System.out.println("yout array is "+ arryOfString);
        
        System.out.println("total length of array is "+ arryOfString.length);
        
    }
    
}
