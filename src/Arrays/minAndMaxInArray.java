/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Arrays;

import java.util.Scanner;

/**
 *
 * @author hp
 */
public class minAndMaxInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int size = sc.nextInt();
        int marks[] =new int[size];
        for(int i = 0; i<size;i++){
            System.out.print("enter the value of index :"+i);
            marks[i]=sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MAX_VALUE;
        for(int i = 0; i<size; i++){
            if(marks[i]<min){
                min=marks[i];
            }
            if(marks[i]>max){
                max= marks[i];
            }
        }
        System.out.println("minValue "+min);
        System.out.println("maxValue "+max);

    }
    
}
