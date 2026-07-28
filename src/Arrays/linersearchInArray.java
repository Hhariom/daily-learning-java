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
public class linersearchInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int size = sc.nextInt();
        int marks[] =new int[size];
        System.out.println("enter the number you want to find");
        int x = sc.nextInt();
        for(int i = 0; i<size;i++){
            System.out.println("enter the value of index :");
            marks[i]=sc.nextInt();
        }
        for(int i = 0;i<size;i++){
            if(marks[i]==x){
                System.out.println("index of your value is :"+i);
            }
        }
    }
    
}
