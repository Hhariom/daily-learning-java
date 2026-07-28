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
public class AgeIdent {
    public static void ageFilter(int age){
       if(age<0){
            System.out.println("invalid input please inter valid input");
        }else if(age<18){
            System.out.println("invalid input please inter valid input");
        }else{
            System.out.println("you are elegible");
        }
    }
    public static void main(String[] args) {
        System.out.println("please inter your age");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        ageFilter(age);
    }
}
