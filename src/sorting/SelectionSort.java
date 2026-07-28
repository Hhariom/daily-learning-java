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
public class SelectionSort {
    public static void prontArry(int arry[]){
        for(int i= 0;i<arry.length;i++){
            System.out.print(arry[i]+",");
        }
    }
    public static void main(String[] args) {
        int arry[] = {7,8,9,1,3,2};
        for(int i=0;i<arry.length-1;i++){
            int smallest = i;
            System.out.println("value of smallest"+smallest);
            for(int j= i+1;j<arry.length;j++){
                if(arry[j]<arry[smallest]){
                    smallest = j;
                System.out.println("value of smallest"+smallest);

                }
            }
            int temp = arry[smallest];
            System.out.println("temp first time "+temp);
            arry[smallest] = arry[i];
            arry[i] = temp;
                        System.out.println("temp UPDATE KE BAD "+temp);

        }
        prontArry(arry);
    }
    
}
