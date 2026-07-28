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
public class BubbleSort {
    public static void prontArry(int arry[]){
        for(int i=0;i<arry.length;i++){
            System.out.print(arry[i]+",");
        }
    }
    public static void main(String[] args) {
        int arry[] = {7,8,1,3,2};
        
        //bobble sort
        for(int i= 0;i<arry.length-1;i++){
            for(int j=0;j<arry.length-i-1;j++){
                System.out.println("the value"+arry[j]+","+arry[j+1]);
                if(arry[j]>arry[j+1]){
                    int temp = arry[j];
                    arry[j]=arry[j+1];
                    arry[j+1]=temp;
                    System.out.println("lat value of temp is "+temp);
                }
            }
        }
        prontArry(arry);
    }
    
}
