/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sorting;

/**
 *
 * @author hp
 */
public class bubbolSort1 {
public static void PrintArry(int arry[]){
    for(int i = 0;i <arry.length;i++){
        System.out.print(arry[i]+",");
    }
}    
    public static void main(String[] args) {
        int arry[] = {8,9,1,3,2,7};
        for(int i= 0;i<arry.length-1;i++){
            for(int j=0;j<arry.length-1-i;j++){
                if(arry[j]>arry[j+1]){
                    int temp = arry[j];
                    arry[j] =arry[j+1];
                    arry[j+1] = temp;
                    System.out.println("printing the array after swip"+j);
                    for(int k = 0;k <arry.length;k++){
                        System.out.print(arry[k]+",");
                        }
                }
                
            }
        }
        PrintArry(arry);
        
    }
}
