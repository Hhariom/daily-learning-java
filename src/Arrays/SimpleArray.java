/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Arrays;
import java.util.*;
/**
 *
 * @author hp
 */
public class SimpleArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter thie size of array");
        int size= sc.nextInt();
        int marks[] = new int[size];
        for(int i = 0;i<size;i++){
            marks[i]=sc.nextInt();
        }
        for(int i=0;i<size;i++){
            System.out.println("the value is :"+marks[i]);
        }
    }
    
}
