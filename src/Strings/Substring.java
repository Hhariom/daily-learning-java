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
public class Substring {
    public static void main(String[] args) {
        System.out.println("please enter your email");
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();
//        String usetname = email.substring(0, email.indexOf("@"));
//        System.out.println("the username is: "+ usetname);
        String username ="";
        for(int i = 0; i<email.length();i++){
            if(email.charAt(i)=='@'){
                break;
            }else{
                username += email.charAt(i);
            }
            
        }
        System.out.println("the suername is "+username);
    }
}
